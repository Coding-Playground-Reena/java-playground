public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Day 1: Today I learned Java file write mode.\n=== My Diary ===\nDay 1: Today I learned Java file write mode.\nDay 2: Today I practiced append mode.", Check.io("", () -> Solution.main(new String[0]))));
    }
}
