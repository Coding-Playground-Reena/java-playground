public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Hello, Alice!", Check.io("Alice\n", () -> Solution.main(new String[0]))));
    }
}
