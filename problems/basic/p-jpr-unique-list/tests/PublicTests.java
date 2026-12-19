public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("[tea, coffee, tea, milk, coffee]\n[tea, coffee, milk]", Check.io("tea coffee tea milk coffee\n", () -> Solution.main(new String[0]))));
    }
}
