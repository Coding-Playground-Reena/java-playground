public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Level F", Check.io("30\n", () -> Solution.main(new String[0])), "Please Input your score:"));
        c.test("sample-2", () -> Check.ordered("Level A", Check.io("95\n", () -> Solution.main(new String[0])), "Please Input your score:"));
        c.test("sample-3", () -> Check.ordered("Input Error!", Check.io("101\n", () -> Solution.main(new String[0])), "Please Input your score:"));
    }
}
