public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Positive Integer", Check.io("5\n", () -> Solution.main(new String[0])), "Please input an integer:"));
        c.test("sample-2", () -> Check.ordered("Not Positive Integer", Check.io("-3\n", () -> Solution.main(new String[0])), "Please input an integer:"));
    }
}
