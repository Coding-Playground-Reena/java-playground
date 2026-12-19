public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("*\n**\n***\n****", Check.io("4\n", () -> Solution.main(new String[0]))));
    }
}
