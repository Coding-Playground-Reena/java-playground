public class PublicTests {
    public static void run(Check c) {
        c.test("third-try", () -> Check.ordered("Incorrect code. Try again.\nIncorrect code. Try again.\nAccess granted. Welcome, agent.", Check.io("20\n33\n42\n", () -> Solution.main(new String[0])), "Please guess the access code:"));
        c.test("locked", () -> Check.ordered("Incorrect code. Try again.\nIncorrect code. Try again.\nAccess denied. Security lockdown initiated.", Check.io("1\n2\n3\n", () -> Solution.main(new String[0])), "Please guess the access code:"));
    }
}
