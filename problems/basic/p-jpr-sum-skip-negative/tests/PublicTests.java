public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Negative numbers are not allowed. Try again.\nTotal sum is: 23", Check.io("10\n5\n-3\n8\n0\n", () -> Solution.main(new String[0])), "Enter a positive number (0 to quit):"));
    }
}
