# 線上外送訂餐

## Order（父類別）

- `private` 欄位：`orderId`（`String`）、`amount`（`double`）
- `Order(String orderId, double amount)`
- `double getAmount()`、`String getOrderId()`
- `void process()`：印出 `Processing generic order: <orderId>, amount: $<amount>`
- `protected void printReceipt()`：印出 `Order <orderId> completed. Total: $<amount>`

## RestaurantOrder（子類別）

- 多一個欄位 `restaurantName`；`RestaurantOrder(String orderId, double amount, String restaurantName)`，用 `super(...)` 設定前兩個
- 覆寫 `process()`：先印 `Processing restaurant order: <restaurantName>, amount: $<amount>`，再呼叫父類別的 `printReceipt()`

## GroceryOrder（子類別）

- 多一個欄位 `storeName`；`GroceryOrder(String orderId, double amount, String storeName)`
- 覆寫 `process()`：先印 `Processing grocery order at <storeName>, amount: $<amount>`，再呼叫 `printReceipt()`

## DiscountHelper

- 建構元是 `private`（不讓人建立物件）
- `static double applyDiscount(double amount, double percent)`：百分比折扣，回傳 `amount × (1 − percent/100)`
- `static double applyDiscount(double amount, int discountAmount)`：固定金額折扣，回傳 `amount − discountAmount`，**不可低於 0**

## 範例

```java
Order o = new RestaurantOrder("R1", 1200.0, "Pasta House");
o.process();
// Processing restaurant order: Pasta House, amount: $1200.0
// Order R1 completed. Total: $1200.0
DiscountHelper.applyDiscount(1200.0, 10.0);  // 1080.0（百分比）
DiscountHelper.applyDiscount(1200.0, 10);    // 1190.0（固定金額）
```

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
