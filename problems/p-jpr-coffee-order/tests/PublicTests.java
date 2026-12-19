public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("== Order Detail ==\nCustomer Name: Alice\nCoffee Type: Latte\nAmount: 2\nTake out? true", Check.io("Alice\nLatte\n2\ntrue\n", () -> Solution.main(new String[0]))));
    }
}
