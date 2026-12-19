public class PublicTests {
    public static void run(Check c) {
        c.test("fail-1", () -> Check.tail("Fail!", Check.io("5\ntest\ntemplate\nelement\nterrible\nestimate\n", () -> Solution.main(new String[0]))));
        c.test("success", () -> Check.tail("Success!", Check.io("3\nalphabet\ntest\ntewsa\n", () -> Solution.main(new String[0]))));
    }
}
