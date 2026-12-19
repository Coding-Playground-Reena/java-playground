public class PublicTests {
    public static void run(Check c) {
        c.test("單筆小計", () -> Check.near(900.0, new BookItem("Java Programming", 450, 2).getTotalPrice()));
        c.test("單筆輸出格式", () -> {
            String out = Check.out(() -> new BookItem("Java Programming", 450, 2).showBookInfo());
            Check.lines("Name: Java Programming\nUnit Price: $450.0\nQuantity: 2\nSubtotal: $900.0\n---------------------", out);
        });
        c.test("整張訂單總額", () -> {
            Order o = new Order();
            o.addItem(new BookItem("Java Programming", 450, 2));
            o.addItem(new BookItem("Data Structure", 600, 1));
            o.addItem(new BookItem("Algorithm", 500, 3));
            Check.near(3000.0, o.getTotal());
        });
    }
}
