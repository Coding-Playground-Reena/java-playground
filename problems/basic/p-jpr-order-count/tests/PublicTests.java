public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Order summary:\napple: 2\nbanana: 3\norange: 1", Check.io("apple,banana,apple,orange,banana,banana\n", () -> Solution.main(new String[0])), "Please enter order list:"));
    }
}
