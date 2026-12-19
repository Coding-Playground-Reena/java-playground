public class PublicTests {
    public static void run(Check c) {
        c.test("s1", () -> Check.tail("1000", Check.io("3\nA45854523\nb55421831\nC66549897\n", () -> Solution.main(new String[0]))));
        c.test("s3", () -> Check.tail("10000000", Check.io("1\nz39818912\n", () -> Solution.main(new String[0]))));
    }
}
