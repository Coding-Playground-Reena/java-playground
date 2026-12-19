public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Finding result: 11", Check.io("10\n", () -> Solution.main(new String[0])), "Please input number n:"));
        c.test("sample-2", () -> Check.ordered("Finding result: 29", Check.io("23\n", () -> Solution.main(new String[0])), "Please input number n:"));
    }
}
