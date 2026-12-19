public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Sorted list(1): [\"AirPods\", \"appleWatch\", \"iMac\", \"iPhone\", \"MacBook\"]\nSorted list(2): [\"MacBook\", \"iPhone\", \"iMac\", \"appleWatch\", \"AirPods\"]\nSorted list(3): [\"iPhone\", \"AirPods\", \"MacBook\", \"iMac\", \"appleWatch\"]", Check.io("", () -> Solution.main(new String[0]))));
    }
}
