public class PublicTests {
    public static void run(Check c) {
        c.test("s1", () -> Check.tail("1000", Check.io("3\nA45854523\nb55421831\nC66549897\n", () -> Solution.main(new String[0]))));
        c.test("s2", () -> Check.tail("2002200", Check.io("5\nd87654321\nE39597522\nf13856495\ng83641259\nH54269897\n", () -> Solution.main(new String[0]))));
    }
}
