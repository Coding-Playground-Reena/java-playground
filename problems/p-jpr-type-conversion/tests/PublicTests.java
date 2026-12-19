public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.tail("== Data Type Conversion Result ==\nAge next year: 26\nYour body temperature: 36.7\nAre you sick? false", Check.io("25\n36.7\nfalse\n", () -> Solution.main(new String[0]))));
    }
}
