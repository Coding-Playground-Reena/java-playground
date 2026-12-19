public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Alice : 90\nBob : 75\nCharlie : 82\nDiana : 95", Check.io("", () -> Solution.main(new String[0]))));
    }
}
