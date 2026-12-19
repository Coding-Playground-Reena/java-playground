public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("******************************\nKnowledge is power\n******************************", Check.io("30\n", () -> Solution.main(new String[0]))));
    }
}
