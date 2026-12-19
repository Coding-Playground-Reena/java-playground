public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("Digit Sum = 23", Check.io("7385\n", () -> Solution.main(new String[0]))));
    }
}
