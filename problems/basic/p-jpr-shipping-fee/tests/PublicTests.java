public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("dist = 19.08\nbillW = 7.35\nfinalPrice = 330", Check.io("12.7 3.4 25.1 17.9 3.26 45 35 28 6000 12 20 0.12 120 10000\n", () -> Solution.main(new String[0]))));
    }
}
