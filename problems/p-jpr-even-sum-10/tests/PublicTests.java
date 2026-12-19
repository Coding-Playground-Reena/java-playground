public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Odd number skipped.\nOdd number skipped.\nOdd number skipped.\nOdd number skipped.\nOdd number skipped.\nTotal of even numbers: 28", Check.io("4\n7\n10\n-5\n0\n13\n8\n3\n6\n9\n", () -> Solution.main(new String[0])), "Enter an integer (1/10):", "Enter an integer (2/10):", "Enter an integer (3/10):", "Enter an integer (4/10):", "Enter an integer (5/10):", "Enter an integer (6/10):", "Enter an integer (7/10):", "Enter an integer (8/10):", "Enter an integer (9/10):", "Enter an integer (10/10):"));
    }
}
