public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Payment Type: Mobile Pay\nActual Price: 900 dollars", Check.io("1000\ntrue\n", () -> Solution.main(new String[0])), "Product Price:", "Mobile Payment?"));
        c.test("sample-2", () -> Check.ordered("Payment Type: Other\nActual Price: 250 dollars", Check.io("250\nfalse\n", () -> Solution.main(new String[0])), "Product Price:", "Mobile Payment?"));
    }
}
