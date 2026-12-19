public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("=== Order A ===\nSubtotal: 1200\nDiscount: 120\nShipping: 0\nTotal: 1080\n=== Order B ===\nSubtotal: 500\nDiscount: 0\nShipping: 80\nTotal: 580", Check.io("2\n450 300\n2 1\n200 150\n1 2\n", () -> Solution.main(new String[0]))));
    }
}
