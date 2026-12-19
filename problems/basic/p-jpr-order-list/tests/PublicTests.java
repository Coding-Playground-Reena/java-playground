public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Ordered item: salad\nRemoved item: toast\nDelete Error\nCurrent order list: [juice, egg, salad]\nTotal items: 3", Check.io("salad\ncoffee\n", () -> Solution.main(new String[0]))));
    }
}
