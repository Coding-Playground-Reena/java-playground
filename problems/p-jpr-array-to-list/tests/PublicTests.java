public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Original scores (array): [88, 95, 70, 100, 66, 45, 82]\nSorted scores (arraylist): [45, 66, 70, 82, 88, 95, 100]", Check.io("88 95 70 100 66 45 82\n", () -> Solution.main(new String[0]))));
    }
}
