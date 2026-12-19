public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Total number of elements: 13\nNumber of elements between 3 and 6: 8", Check.io("", () -> Solution.main(new String[0]))));
    }
}
