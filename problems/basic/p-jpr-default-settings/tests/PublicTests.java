public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("English\nLight\n70", Check.io("", () -> Solution.main(new String[0]))));
    }
}
