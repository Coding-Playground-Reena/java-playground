public class PublicTests {
    public static void run(Check c) {
        c.test("建立一本書並取得資訊", () -> {
            Book b = new Book("Java Class", "Alice", 2021);
            Check.eq("Java Class by Alice (2021)", b.info());
        });
        c.test("欄位有被設定", () -> {
            Book b = new Book("X", "Y", 1999);
            Check.eq("X", b.title);
            Check.eq("Y", b.author);
            Check.eq(1999, b.year);
        });
    }
}
