public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("scores_A = [80, 75, 90, 85, 100]\nscores_B = [70, 75, 90, 85, 100]\nGroup A - Total: 430, Average: 86.0, Max: 100, Min: 75\nGroup B - Total: 420, Average: 84.0, Max: 100, Min: 70\nAre both groups exactly the same? false", Check.io("80 75 90 85 100\n70 75 90 85 100\n", () -> Solution.main(new String[0]))));
    }
}
