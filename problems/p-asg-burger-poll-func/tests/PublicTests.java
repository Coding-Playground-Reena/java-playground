public class PublicTests {
    public static void run(Check c) {
        c.test("single-burger", () -> Check.lines("Burger:\n[Bacon]\nPopular:\nBacon 3\n[Colt, Falco, Gabi]", Check.io("Gabi Bacon\nFalco Bacon\nColt Bacon\nend\n", () -> Solution.main(new String[0]))));
    }
}
