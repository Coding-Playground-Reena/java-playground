public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Missing responses at index: 1, 4\nOrdered lunch: 3\nDid not order lunch: 2\nNo response: 2", Check.io("true null false true null true false\n", () -> Solution.main(new String[0]))));
    }
}
