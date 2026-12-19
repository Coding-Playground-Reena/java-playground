public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("Successful", Check.io("3\n4\n5\n", () -> Solution.main(new String[0]))));
        c.test("sample-2", () -> Check.tail("Failed", Check.io("7\n7\n7\n", () -> Solution.main(new String[0]))));
    }
}
