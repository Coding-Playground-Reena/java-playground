public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("Is it odd number? true\nIs it even number? false", Check.io("5\n", () -> Solution.main(new String[0]))));
    }
}
