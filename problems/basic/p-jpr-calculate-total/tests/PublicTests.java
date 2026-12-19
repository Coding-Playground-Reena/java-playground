public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Final price: 450.00", Check.io("100 200 150\n", () -> Solution.main(new String[0]))));
        c.test("sample-2", () -> Check.lines("Final price: 617.50", Check.io("300 250 100\n", () -> Solution.main(new String[0]))));
        c.test("sample-3", () -> Check.lines("Final price: 1170.00", Check.io("500 600 200\n", () -> Solution.main(new String[0]))));
    }
}
