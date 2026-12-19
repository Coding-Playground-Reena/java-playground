public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Invalid amount.\nInsufficient balance.\nTransfer successful.\nRemaining balance: 3500", Check.io("-100\n6000\n1500\n", () -> Solution.main(new String[0])), "Enter transfer amount:"));
    }
}
