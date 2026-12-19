public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Invalid input. Please enter a non-negative number.\nAudience 1 bought 3 tickets, Total = 750 dollar\nAudience 2 bought 5 tickets, Total = 1125 dollar\nAudience 3 bought 4 tickets, Total = 900 dollar\nAudience 4 bought 0 tickets, Total = 0 dollar\nFinal totals = [750, 1125, 900, 0]", Check.io("4\n3\n-1\n5\n4\n0\n", () -> Solution.main(new String[0])), "Enter number of audiences:", "Please enter tickets for audience 1:", "Please enter tickets for audience 2:", "Please enter tickets for audience 3:", "Please enter tickets for audience 4:", "Please enter tickets for audience 5:", "Please enter tickets for audience 6:", "Please enter tickets for audience 7:", "Please enter tickets for audience 8:", "Please enter tickets for audience 9:", "Please enter tickets for audience 10:"));
    }
}
