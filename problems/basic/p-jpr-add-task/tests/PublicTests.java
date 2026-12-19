public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Current to-do list: [Finish homework, Buy milk, Go jogging]", Check.io("Buy milk\nGo jogging\n", () -> Solution.main(new String[0]))));
    }
}
