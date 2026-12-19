public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Annual Income: 750000 TWD\nApplicable Tax Rate: 12%\nTax Amount: 90000 TWD", Check.io("750000\n", () -> Solution.main(new String[0])), "Enter your annual income:"));
    }
}
