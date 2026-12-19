public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("true", Check.io("1 2 3\n", () -> Solution.main(new String[0]))));
        c.test("sample-2", () -> Check.tail("false", Check.io("3 2 1\n", () -> Solution.main(new String[0]))));
    }
}
