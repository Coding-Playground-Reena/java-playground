public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("nums = [10, 20, 30, 40, 50]", Check.io("5\n10\n20\n30\n40\n50\n", () -> Solution.main(new String[0])), "Please input nums[0] =", "Please input nums[1] =", "Please input nums[2] =", "Please input nums[3] =", "Please input nums[4] =", "Please input nums[5] =", "Please input nums[6] =", "Please input nums[7] =", "Please input nums[8] =", "Please input nums[9] =", "Please input nums[10] =", "Please input nums[11] ="));
    }
}
