public class PublicTests {
    public static void run(Check c) {
        c.test("sample-1", () -> Check.ordered("{Amy=false}\nSystem terminate.", Check.io("1\nAmy\ny\n2\nAmy\nn\n4\n5\n", () -> Solution.main(new String[0])), "Please choose an operation:", "1. Add student", "2. Modify homework status", "3. Delete student", "4. Show all records", "5. Exit", "=>", "Please enter student name:", "Has the homework been completed? (y/n):", "Please enter the student name to modify:", "Please enter the student name to delete:"));
    }
}
