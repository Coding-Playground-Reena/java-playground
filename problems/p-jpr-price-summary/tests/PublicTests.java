public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("Total Price: 500\nAverage Price: 166.67", Check.io("100 250 150\n", () -> Solution.main(new String[0]))));
    }
}
