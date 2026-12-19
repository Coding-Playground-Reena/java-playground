public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("array: [15, 8, 21, 6, 33, 10, 4]\n3 odd numbers, and 4 even numbers\nmaximum odd number: 33\nmaximum even number: 10", Check.io("7\n15\n8\n21\n6\n33\n10\n4\n", () -> Solution.main(new String[0]))));
    }
}
