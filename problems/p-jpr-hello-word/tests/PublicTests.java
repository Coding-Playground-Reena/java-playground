public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("You said hello!", Check.io("hello\n", () -> Solution.main(new String[0])), "Enter a word:"));
        c.test("sample-2", () -> Check.ordered("Wrong word.", Check.io("Hello\n", () -> Solution.main(new String[0])), "Enter a word:"));
    }
}
