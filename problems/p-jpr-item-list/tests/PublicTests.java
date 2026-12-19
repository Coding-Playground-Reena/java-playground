public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Valid items:\n- apple\n- banana\n- orange", Check.io("   apple, banana, , orange ,, \n", () -> Solution.main(new String[0])), "Please input item list:"));
    }
}
