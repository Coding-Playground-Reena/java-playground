public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Scores entered: [85, 70, 90, 40, 100]\nScore: 85\nScore: 70\nScore: 90\nScore: 40\nScore: 100\nTotal: 385\nAverage: 77.0\nPass count: 4\nFail count: 1", Check.io("85, 70, 90, 40, 100\n", () -> Solution.main(new String[0])), "Please input students’ score:"));
    }
}
