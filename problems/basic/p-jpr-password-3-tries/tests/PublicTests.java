public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Password entered more than three times!", Check.io("1111\n2222\n0000\n", () -> Solution.main(new String[0])), "Please input the password:"));
        c.test("sample-2", () -> Check.ordered("Password Correct. Welcome to the system!", Check.io("0000\n1234\n", () -> Solution.main(new String[0])), "Please input the password:"));
        c.test("sample-3", () -> Check.ordered("Password Correct. Welcome to the system!", Check.io("1234\n", () -> Solution.main(new String[0])), "Please input the password:"));
    }
}
