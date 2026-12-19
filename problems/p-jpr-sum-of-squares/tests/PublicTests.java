public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("result = 50", Check.io("3\n5\n", () -> Solution.main(new String[0]))));
    }
}
