public class PublicTests {
    public static void run(Check c) {
        c.test("login-2fa", () -> Check.tail("Login Successful\nPlease complete two-factor authentication.", Check.io("true\n12345\ntrue\n", () -> Solution.main(new String[0]))));
        c.test("bad-password", () -> Check.tail("Login Failed", Check.io("true\n12333\nfalse\n", () -> Solution.main(new String[0]))));
        c.test("bad-account", () -> Check.tail("Login Failed", Check.io("false\n12345\ntrue\n", () -> Solution.main(new String[0]))));
    }
}
