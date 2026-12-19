public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("All player records: {Amy=1350, Bob=950}\nBob has been removed. Score was: 950\nPlayer not found. Cannot remove.\nAmy has been removed. Score was: 1350\nNo data in dictionary.\nExiting program. Goodbye.", Check.io("1\nAmy\n1200\n1\nBob\n950\n1\nAmy\n1350\n4\n2\nBob\n2\nTom\n3\n3\n5\n", () -> Solution.main(new String[0])), "Enter your choice (1-5):", "Enter player name to remove:", "Enter player name:", "Enter score:"));
    }
}
