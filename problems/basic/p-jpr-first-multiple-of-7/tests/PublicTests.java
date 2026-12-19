public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("The first number divisible by 7 is 14", Check.io("12\n20\n18\n14\n", () -> Solution.main(new String[0])), "Enter a list of integers separated by spaces:"));
        c.test("sample-2", () -> Check.ordered("The first number divisible by 7 is 21", Check.io("5 10 21 7\n", () -> Solution.main(new String[0])), "Enter a list of integers separated by spaces:"));
    }
}
