public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Result: [-20, -21]", Check.io("-18\n-20\n-19\n-17\n-21\n-20\n", () -> Solution.main(new String[0]))));
    }
}
