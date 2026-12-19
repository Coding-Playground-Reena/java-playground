public class PublicTests {
    public static void run(Check c) {
        c.test("s2", () -> Check.tail("Will is at [3,-1].\nPeter is at [-3,-2].\nWill's path: [[0, 0], [0, -1], [1, -1], [2, -1], [3, -1]]\nPeter's path: [[0, 0], [0, -1], [-1, -1], [-2, -1], [-2, 0], [-3, 0], [-3, -1], [-3, -2]]\nWill's distance from origin: 4\nPeter's distance from origin: 5", Check.io("BRBBB\nBRRRBBRRRBRBRBB\n", () -> Solution.main(new String[0]))));
        c.test("s3", () -> Check.tail("Will is at [0,-3].\nPeter is at [0,3].\nWill's path: [[0, 0], [0, -1], [0, -2], [0, -3]]\nPeter's path: [[0, 0], [0, 1], [0, 2], [0, 3]]\nWill's distance from origin: 3\nPeter's distance from origin: 3", Check.io("BBB\nRRBBB\n", () -> Solution.main(new String[0]))));
    }
}
