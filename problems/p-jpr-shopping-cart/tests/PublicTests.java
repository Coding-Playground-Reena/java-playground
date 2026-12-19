public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Final shopping cart: [\"milk\"]\nTotal 1 product(s).", Check.io("apple\nbanana\napple\nmilk\nbanana\n", () -> Solution.main(new String[0])), "Please input product 1:", "Please input product 2:", "Please input product 3:", "Please input product 4:", "Please input product 5:"));
    }
}
