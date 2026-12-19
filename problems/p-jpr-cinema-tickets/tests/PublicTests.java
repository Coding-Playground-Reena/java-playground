public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Total tickets sold: 12\nNumber of audiences who bought 3 or more tickets: 2\nAudience 1 bought 2 tickets.\nAudience 2 bought 4 tickets.\nAudience 3 bought 1 tickets.\nAudience 4 bought 3 tickets.\nAudience 5 bought 2 tickets.", Check.io("5\n2\n4\n1\n3\n2\n", () -> Solution.main(new String[0]))));
    }
}
