# 旅館訂房與折扣

設計 `Booking` 類別管理一筆訂單，以及 `PriceRules` 提供各房型的最低單晚價格。

## PriceRules

`static int minPrice(String roomType)`：`"Standard"` → 1000、`"Deluxe"` → 2000、`"Suite"` → 3500，其他房型回傳 0。

## Booking

所有欄位都要是 `private`，外部只能透過方法操作。

**三個建構元**

1. `Booking(String name)`：房型 `"Standard"`、1 晚、單晚價格＝Standard 的最低價
2. `Booking(String name, String roomType)`：1 晚，單晚價格＝該房型的最低價
3. `Booking(String name, String roomType, int nights, int pricePerNight)`：完整指定。
   如果 `pricePerNight` 低於該房型的最低價，要**印出** `Adjusted to minimum price.`（一行），並把單晚價格調成最低價。

**方法**

- `int getTotal()`：`晚數 × 單晚價格 − 目前累計折扣`
- `void applyDiscount(int percent)`：打折，折扣金額是 `原總價 × percent / 100`（整數除法）
- `void applyDiscount(double amount)`：固定金額折扣（取整數部分：`(int) amount`）
- 兩種折扣可以疊加，但累計折扣**不可超過**原總價（超過就等於原總價，總價變 0）
- `boolean isValid()`：`private` 的檢查用方法可以自己另外寫；這個公開方法回傳「姓名不是空字串、晚數 ≥ 1、單晚價格 > 0」
- `void confirm()`：合法就印 `Booking confirmed.`，否則印 `Invalid booking.`
- `String notification()`：回傳 `Notify: <name> - <roomType> for <nights> night(s).`

## 範例

```java
Booking b = new Booking("Bob", "Deluxe");
b.applyDiscount(500.0);
b.getTotal();        // 1500
new Booking("Carol", "Suite", 2, 3000);   // 印出 Adjusted to minimum price.
```

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
