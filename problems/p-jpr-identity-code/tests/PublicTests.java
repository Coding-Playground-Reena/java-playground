public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Account Type: Normal User\nRegister Date: 2025-07-26\nVerify Code: Z", Check.io("A20250726Z\n", () -> Solution.main(new String[0])), "Please input your identity code:"));
        c.test("sample-2", () -> Check.ordered("Account Type: Administrator\nRegister Date: 1999-12-31\nVerify Code: k", Check.io("B19991231k\n", () -> Solution.main(new String[0])), "Please input your identity code:"));
    }
}
