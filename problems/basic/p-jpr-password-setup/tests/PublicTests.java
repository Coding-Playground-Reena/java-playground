public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Username Error", Check.io("admin_sam\n", () -> Solution.main(new String[0])), "Enter your username:", "Set your password:", "Set your password again:"));
        c.test("sample-2", () -> Check.ordered("Password too short. Try again.\nPassword Setup Success\nWelcome sam\nYour password is ******45", Check.io("user_sam\n12345\nabc12345\n", () -> Solution.main(new String[0])), "Enter your username:", "Set your password:", "Set your password again:"));
        c.test("sample-3", () -> Check.ordered("Password too short. Try again.\nPassword Setup Failed", Check.io("user_ken\nabc\n1234567\n", () -> Solution.main(new String[0])), "Enter your username:", "Set your password:", "Set your password again:"));
    }
}
