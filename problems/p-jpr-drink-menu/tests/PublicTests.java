public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("You chose Green Tea, and the price is 25.", Check.io("2\n", () -> Solution.main(new String[0])), "Please input a number:"));
        c.test("sample-2", () -> Check.ordered("Invalid Input!", Check.io("5\n", () -> Solution.main(new String[0])), "Please input a number:"));
    }
}
