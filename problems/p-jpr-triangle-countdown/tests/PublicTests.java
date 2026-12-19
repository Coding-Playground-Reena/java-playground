public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("5\n54\n543\n5432\n54321", Check.io("", () -> Solution.main(new String[0]))));
    }
}
