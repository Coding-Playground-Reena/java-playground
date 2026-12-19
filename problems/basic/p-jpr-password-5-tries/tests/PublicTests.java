public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Wrong password, please wait 1 seconds...\nWrong password, please wait 2 seconds...\nAccess granted", Check.io("1234\nabc\nadmin\n", () -> Solution.main(new String[0])), "Enter password:"));
        c.test("sample-2", () -> Check.ordered("Wrong password, please wait 1 seconds...\nWrong password, please wait 2 seconds...\nWrong password, please wait 3 seconds...\nWrong password, please wait 4 seconds...\nWrong password, please wait 5 seconds...\nAccess denied", Check.io("pass\n0000\ntest\n9999\nroot\n", () -> Solution.main(new String[0])), "Enter password:"));
    }
}
