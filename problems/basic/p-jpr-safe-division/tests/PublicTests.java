public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("6\nProgram finished.", Check.io("2\n5\n", () -> Solution.main(new String[0])), "Enter index:", "Enter divisor:"));
        c.test("sample-2", () -> Check.ordered("Error: index out of range.\nProgram finished.", Check.io("7\n5\n", () -> Solution.main(new String[0])), "Enter index:", "Enter divisor:"));
        c.test("sample-3", () -> Check.ordered("Error: cannot divide by zero.\nProgram finished.", Check.io("1\n0\n", () -> Solution.main(new String[0])), "Enter index:", "Enter divisor:"));
        c.test("sample-4", () -> Check.ordered("Error: please enter integers.\nProgram finished.", Check.io("abc\n2\n", () -> Solution.main(new String[0])), "Enter index:", "Enter divisor:"));
    }
}
