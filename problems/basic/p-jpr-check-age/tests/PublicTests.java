public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Age is valid: 25\njava.lang.IllegalArgumentException: Invalid age thrown\njava.lang.IllegalArgumentException: Invalid age thrown", Check.io("25\n-5\n150\n", () -> Solution.main(new String[0])), "Enter age:"));
    }
}
