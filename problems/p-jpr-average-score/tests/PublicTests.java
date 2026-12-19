public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Invalid score. Skipped.\nScore above 100 entered. Stopping input.\nAverage score: 81.67", Check.io("80\n75\n-5\n90\n105\n", () -> Solution.main(new String[0])), "Enter a score (0-100):"));
    }
}
