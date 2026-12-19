import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/** 測試用的小工具（評分與本機執行共用）。測試檔 PublicTests／HiddenTests 只用這裡的方法。 */
public final class Check {
    /** 一個沒通過的檢查：expected／actual 只在『隱藏測資』且學生選擇查看時才會顯示給學生。 */
    public static final class Fail extends RuntimeException {
        public final String expected, actual;
        public Fail(String message, String expected, String actual) { super(message); this.expected = expected; this.actual = actual; }
    }

    public interface Body { void run() throws Throwable; }
    record Case(String name, Body body) {}
    private final List<Case> cases = new ArrayList<>();

    public void test(String name, Body body) { cases.add(new Case(name, body)); }
    List<Case> cases() { return cases; }

    public static void eq(Object expected, Object actual) { eq(expected, actual, "結果不對"); }
    public static void eq(Object expected, Object actual, String msg) {
        String e = String.valueOf(expected), a = String.valueOf(actual);
        if (!e.equals(a)) throw new Fail(msg, e, a);
    }
    public static void near(double expected, double actual) {
        if (Math.abs(expected - actual) > 1e-6) throw new Fail("數值不對", String.valueOf(expected), String.valueOf(actual));
    }
    public static void yes(boolean cond, String msg) { if (!cond) throw new Fail(msg, "true", "false"); }
    public static void no(boolean cond, String msg) { if (cond) throw new Fail(msg, "false", "true"); }
    /** 輸出要一致：比對時忽略每行行尾空白與結尾空行。 */
    public static void lines(String expected, String actual) {
        String e = norm(expected), a = norm(actual);
        if (!e.equals(a)) throw new Fail("輸出不對", e, a);
    }
    static String norm(String s) {
        String[] ls = s.replace("\r\n", "\n").split("\n", -1);
        StringBuilder sb = new StringBuilder();
        for (String l : ls) sb.append(l.stripTrailing()).append('\n');
        return sb.toString().stripTrailing();
    }
    /** 執行 body，回傳這段期間印到 System.out 的內容。 */
    public static String out(Body body) {
        PrintStream old = System.out;
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buf, true, java.nio.charset.StandardCharsets.UTF_8));
        try { body.run(); } catch (Fail f) { throw f; } catch (Throwable t) { throw new RuntimeException(t); }
        finally { System.setOut(old); }
        return buf.toString(java.nio.charset.StandardCharsets.UTF_8);
    }
    public static <T> T get(Supplier<T> s) { return s.get(); }
}
