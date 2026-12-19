public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("[80, 90, 60]\nAverage = 76.66666666666667", Check.io("55 80 42 90 60\n", () -> Solution.main(new String[0]))));
    }
}
