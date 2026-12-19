public class PublicTests {
    public static void run(Check c) {
        c.test("新增、人數與搜尋", () -> {
            ClassDirectory d = new ClassDirectory("CS01");
            d.addStudent("1101", "Alice", "0912-000-001");
            d.addStudent("1103", "Bob", "0912-000-003");
            Check.eq(2, d.count());
            Check.eq("Bob", d.findById("1103").name);
            Check.yes(d.findById("9999") == null, "找不到應該是 null");
        });
        c.test("依學號排序列出", () -> {
            ClassDirectory d = new ClassDirectory("CS01");
            d.addStudent("1101", "Alice", "0912-000-001");
            d.addStudent("1103", "Bob", "0912-000-003");
            d.addStudent("1102", "Carol", "0912-000-002");
            Check.eq("1101 Alice 0912-000-001\n1102 Carol 0912-000-002\n1103 Bob 0912-000-003", d.listAll());
        });
    }
}
