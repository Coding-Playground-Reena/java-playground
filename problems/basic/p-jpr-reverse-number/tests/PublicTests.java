public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("54321", Check.io("12345\n", () -> Solution.main(new String[0]))));
    }
}
