public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Average score for each class: [83.4, 85.75, 70.0, 91.0]\nHighest score: 95\nLowest score: 65", Check.io("", () -> Solution.main(new String[0]))));
    }
}
