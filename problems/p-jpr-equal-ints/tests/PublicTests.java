public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("false", Check.io("15\n16\n", () -> Solution.main(new String[0]))));
        c.test("sample-2", () -> Check.tail("true", Check.io("8\n8\n", () -> Solution.main(new String[0]))));
    }
}
