public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.lines("Total sales for each department: [72, 63, 55, 90, 80]\nDepartment with the highest sales: Department 4 (90 thousand)", Check.io("32 40\n28 35\n25 30\n40 50\n38 42\n", () -> Solution.main(new String[0]))));
    }
}
