public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("1\n12\n123\n1234\n12345", Check.io("", () -> Solution.main(new String[0]))));
    }
}
