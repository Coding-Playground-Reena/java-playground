public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Login successful.", Check.io("admin\nSecret123\n", () -> Solution.main(new String[0])), "Enter username:", "Enter password:"));
        c.test("sample-2", () -> Check.ordered("Incorrect password.", Check.io("admin\nsecret123\n", () -> Solution.main(new String[0])), "Enter username:", "Enter password:"));
        c.test("sample-3", () -> Check.ordered("Username not found.", Check.io("user\nSecret123\n", () -> Solution.main(new String[0])), "Enter username:", "Enter password:"));
    }
}
