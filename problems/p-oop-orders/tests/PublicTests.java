public class PublicTests {
    public static void run(Check c) {
        c.test("父類別 process", () -> Check.lines("Processing generic order: G1, amount: $50.0", Check.out(() -> new Order("G1", 50).process())));
        c.test("餐廳訂單", () -> Check.lines("Processing restaurant order: Pasta House, amount: $1200.0\nOrder R1 completed. Total: $1200.0",
                Check.out(() -> new RestaurantOrder("R1", 1200.0, "Pasta House").process())));
        c.test("超商訂單", () -> Check.lines("Processing grocery order at Mart, amount: $800.0\nOrder G2 completed. Total: $800.0",
                Check.out(() -> new GroceryOrder("G2", 800.0, "Mart").process())));
        c.test("兩種折扣", () -> {
            Check.near(1080.0, DiscountHelper.applyDiscount(1200.0, 10.0));
            Check.near(1190.0, DiscountHelper.applyDiscount(1200.0, 10));
        });
    }
}
