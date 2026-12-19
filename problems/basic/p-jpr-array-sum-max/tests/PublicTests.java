public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("Sum = 390\nMax = 90\nscores = [80, 90, 75, 60, 85]", Check.io("5\n80\n90\n75\n60\n85\n", () -> Solution.main(new String[0])), "Please input scores[0] =", "Please input scores[1] =", "Please input scores[2] =", "Please input scores[3] =", "Please input scores[4] =", "Please input scores[5] =", "Please input scores[6] =", "Please input scores[7] =", "Please input scores[8] =", "Please input scores[9] =", "Please input scores[10] =", "Please input scores[11] ="));
    }
}
