public class PublicTests {
    public static void run(Check c) {
        c.test("名稱依字母排序", () -> {
            Check.eq("Chocolate Pancake", new SweetPancake("Chocolate").name());
            Check.eq("Corn Ham Tuna Vegetable Pancake", new SavoryPancake("Tuna", "Corn", "Ham").name());
        });
        c.test("一種配料沒有折扣", () -> {
            Check.eq(32, new SweetPancake("Chocolate").price());
            Check.eq(60, new SavoryPancake("SmokedChicken").price());
        });
        c.test("甜味三種配料", () -> Check.eq(49, new SweetPancake("Chocolate", "Honey", "Matcha").price()));
        c.test("收據", () -> Check.eq("---Tin House Pancake Receipt---\nChocolate Pancake: 32\nTotal : 32",
                Receipt.receipt(java.util.List.of(new SweetPancake("Chocolate")))));
    }
}
