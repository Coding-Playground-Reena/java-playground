public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Branch 1 average score: 3.5\nBranch 2 average score: 4.5\nBranch 3 average score: 3.0\nBest performing branch: Branch 2", Check.io("4 3 5 2\n5 4 4 5\n3 2 3 4\n", () -> Solution.main(new String[0]))));
    }
}
