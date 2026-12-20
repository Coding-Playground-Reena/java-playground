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
    /** 把 stdin 當成鍵盤輸入餵給 body（例如呼叫學生的 main），回傳這段期間印到 System.out 的內容。 */
    public static String io(String stdin, Body body) {
        java.io.InputStream old = System.in;
        System.setIn(new java.io.ByteArrayInputStream(stdin.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
        try { return out(body); } finally { System.setIn(old); }
    }
    /** 只比對輸出的最後幾行（行數＝預期輸出的行數）；每一行前面都可以多出提示文字（System.out.print 的提示會黏在輸出前面）。 */
    public static void tail(String expected, String actual) {
        String[] e = norm(expected).split("\n", -1), a = norm(actual).split("\n", -1);
        if (a.length < e.length) throw new Fail("輸出不對", norm(expected), norm(actual));
        for (int i = 0; i < e.length; i++) {
            if (!endsWith(a[a.length - e.length + i], e[i])) throw new Fail("輸出不對", norm(expected), norm(actual));
        }
    }
    /** line 以 exp 結尾（前面可以有提示文字）。數字開頭的預期不能緊貼著別的數字：20 不能被 120 滿足。 */
    static boolean endsWith(String line, String exp) {
        if (!line.endsWith(exp)) return false;
        if (!exp.isEmpty() && (Character.isDigit(exp.charAt(0)) || exp.charAt(0) == '-')) {
            String pre = line.substring(0, line.length() - exp.length());
            if (pre.isEmpty()) return true;
            char c = pre.charAt(pre.length() - 1);
            return !(Character.isLetterOrDigit(c) || c == '.' || c == '-');
        }
        return true;
    }
    /** 先把輸出裡的提示文字（noise）拿掉、丟掉空行，再逐行比對。 */
    public static void ordered(String expected, String actual, String... noise) {
        String t = actual;
        for (String n : noise) t = t.replace(n, "");
        StringBuilder sb = new StringBuilder();
        for (String l : t.replace("\r\n", "\n").split("\n")) if (!l.isBlank()) sb.append(l.strip()).append('\n');
        if (!norm(expected).equals(norm(sb.toString()))) throw new Fail("輸出不對", norm(expected), norm(actual));
    }
    public static <T> T get(Supplier<T> s) { return s.get(); }
}
