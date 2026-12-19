public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Wrong password, 2 tries left\nWrong password, 1 tries left\nLogin successful\nWithdrawn $500. Remaining balance: $500\nInsufficient funds.\nInvalid amount.\nWithdrawn $500. Remaining balance: $0\nTransaction complete. Remaining balance: $0", Check.io("1111\n0000\n1234\n500\n600\n-20\n500\n0\n", () -> Solution.main(new String[0])), "Enter password:", "Enter amount to withdraw:"));
    }
}
