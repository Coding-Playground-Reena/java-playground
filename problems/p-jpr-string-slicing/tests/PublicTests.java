public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("J\n!\nJav\nfun!\n!nuf si avaJ", Check.io("Java is fun!\n", () -> Solution.main(new String[0]))));
    }
}
