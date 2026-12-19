public class PublicTests {
    public static void run(Check c) {
        c.test("最低價規則", () -> {
            Check.eq(1000, PriceRules.minPrice("Standard"));
            Check.eq(3500, PriceRules.minPrice("Suite"));
            Check.eq(0, PriceRules.minPrice("Castle"));
        });
        c.test("只給姓名：預設 Standard、1 晚", () -> {
            Booking b = new Booking("Alice");
            Check.eq(1000, b.getTotal());
            Check.eq("Notify: Alice - Standard for 1 night(s).", b.notification());
        });
        c.test("固定金額折扣", () -> {
            Booking b = new Booking("Bob", "Deluxe");
            b.applyDiscount(500.0);
            Check.eq(1500, b.getTotal());
        });
        c.test("價格太低會被調整並印出訊息", () -> {
            Booking[] holder = new Booking[1];
            String out = Check.out(() -> holder[0] = new Booking("Carol", "Suite", 2, 3000));
            Check.lines("Adjusted to minimum price.", out);
            Check.eq(7000, holder[0].getTotal());
        });
        c.test("確認訂單", () -> Check.lines("Booking confirmed.", Check.out(() -> new Booking("Alice").confirm())));
    }
}
