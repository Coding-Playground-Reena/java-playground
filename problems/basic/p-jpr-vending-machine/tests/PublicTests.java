public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("You selected: Soda\nPrice: 35 TWD\nInserted: 50 TWD\nChange: 15 TWD\nThank you for your purchase!", Check.io("B2\n50\n", () -> Solution.main(new String[0])), "Enter drink code:", "Insert money:"));
        c.test("sample-2", () -> Check.ordered("You selected: Juice\nPrice: 45 TWD\nInserted: 30 TWD\nInsufficient funds. You need 15 more TWD.", Check.io("C3\n30\n", () -> Solution.main(new String[0])), "Enter drink code:", "Insert money:"));
        c.test("sample-3", () -> Check.ordered("Invalid drink code. Please try again.", Check.io("D4\n50\n", () -> Solution.main(new String[0])), "Enter drink code:", "Insert money:"));
    }
}
