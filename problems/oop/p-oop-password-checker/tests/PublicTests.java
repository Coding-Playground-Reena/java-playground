public class PublicTests {
    public static void run(Check c) {
        c.test("長度", () -> {
            Check.yes(PasswordChecker.isLongEnough("12345678"), "8 個字元算夠長");
            Check.no(PasswordChecker.isLongEnough("1234567"), "7 個字元不夠長");
        });
        c.test("數字與大寫", () -> {
            Check.yes(PasswordChecker.hasDigit("ab1"), "有數字");
            Check.no(PasswordChecker.hasDigit("abc"), "沒有數字");
            Check.yes(PasswordChecker.hasUpper("aBc"), "有大寫");
            Check.no(PasswordChecker.hasUpper("abc1"), "沒有大寫");
        });
        c.test("強密碼", () -> {
            Check.yes(PasswordChecker.isStrong("Passw0rdX"), "應該是強密碼");
            Check.no(PasswordChecker.isStrong("password"), "全小寫沒有數字");
        });
    }
}
