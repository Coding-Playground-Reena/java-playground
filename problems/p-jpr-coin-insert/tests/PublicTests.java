public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Invalid coin.\nTotal amount: 20\nCoins inserted: 3", Check.io("3\n5\n10\n5\n", () -> Solution.main(new String[0])), "Insert coin (1, 5, 10):"));
    }
}
