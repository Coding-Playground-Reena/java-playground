import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * java Runner <結果檔> <scope:類別>...
 * 例：java Runner out.jsonl public:PublicTests hidden:HiddenTests
 * 每個測試的結果寫成一行 JSON 到結果檔（不寫 stdout，因為學生的程式也會印東西）。
 * 每個測試最多 3 秒；超時就標失敗並繼續（卡住的執行緒是 daemon，不會擋住結束）。
 */
public final class Runner {
    static String esc(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (char c : (s == null ? "" : s).toCharArray()) {
            switch (c) {
                case '"' -> b.append("\\\""); case '\\' -> b.append("\\\\");
                case '\n' -> b.append("\\n"); case '\r' -> b.append("\\r"); case '\t' -> b.append("\\t");
                default -> { if (c < 0x20) b.append(String.format("\\u%04x", (int) c)); else b.append(c); }
            }
        }
        return b.append('"').toString();
    }
    static String clip(String s) { return s != null && s.length() > 1000 ? s.substring(0, 1000) + "…（已截斷）" : s; }

    public static void main(String[] args) throws Exception {
        Path resultFile = Path.of(args[0]);
        java.io.PrintStream realOut = System.out;
        List<String> lines = new ArrayList<>();
        for (int i = 1; i < args.length; i++) {
            String scope = args[i].substring(0, args[i].indexOf(':')), cls = args[i].substring(args[i].indexOf(':') + 1);
            Check check = new Check();
            try {
                Class.forName(cls).getMethod("run", Check.class).invoke(null, check);
            } catch (Throwable t) {
                Throwable c = t.getCause() != null ? t.getCause() : t;
                lines.add("{\"scope\":" + esc(scope) + ",\"name\":\"(載入失敗)\",\"pass\":false,\"reason\":\"error\",\"error\":" + esc(c.getClass().getSimpleName()) + "}");
                continue;
            }
            for (Check.Case cs : check.cases()) {
                ExecutorService ex = Executors.newSingleThreadExecutor(r -> { Thread th = new Thread(r); th.setDaemon(true); return th; });
                Future<?> f = ex.submit(() -> { try { cs.body().run(); } catch (Throwable t) { throw new RuntimeException(t); } });
                String line;
                try {
                    f.get(3, TimeUnit.SECONDS);
                    line = "{\"scope\":" + esc(scope) + ",\"name\":" + esc(cs.name()) + ",\"pass\":true}";
                } catch (TimeoutException te) {
                    line = "{\"scope\":" + esc(scope) + ",\"name\":" + esc(cs.name()) + ",\"pass\":false,\"reason\":\"timeout\"}";
                } catch (ExecutionException ee) {
                    Throwable t = ee.getCause().getCause() != null ? ee.getCause().getCause() : ee.getCause();
                    while (t instanceof RuntimeException && t.getCause() != null && !(t instanceof Check.Fail)) t = t.getCause();
                    if (t instanceof Check.Fail cf) {
                        line = "{\"scope\":" + esc(scope) + ",\"name\":" + esc(cs.name()) + ",\"pass\":false,\"reason\":\"wrong\",\"expected\":" + esc(clip(cf.expected)) + ",\"actual\":" + esc(clip(cf.actual)) + ",\"message\":" + esc(cf.getMessage()) + "}";
                    } else {
                        line = "{\"scope\":" + esc(scope) + ",\"name\":" + esc(cs.name()) + ",\"pass\":false,\"reason\":\"error\",\"error\":" + esc(t.getClass().getSimpleName() + (t.getMessage() == null ? "" : ": " + t.getMessage())) + "}";
                    }
                } finally { f.cancel(true); ex.shutdownNow(); System.setOut(realOut); }
                lines.add(line);
            }
        }
        Files.write(resultFile, (String.join("\n", lines) + "\n").getBytes(StandardCharsets.UTF_8));
        System.exit(0);
    }
}
