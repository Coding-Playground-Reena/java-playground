public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Finding result: 15", Check.io("1\n", () -> Solution.main(new String[0])), "Please input number n:"));
        c.test("sample-2", () -> Check.ordered("Finding result: 105", Check.io("100\n", () -> Solution.main(new String[0])), "Please input number n:"));
    }
}
