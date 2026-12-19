# 線上書店購物車

使用者可以購買多本書。請設計兩個類別：`BookItem`（一筆購買的書）與 `Order`（整張訂單）。

## BookItem

- 建構元：`BookItem(String title, double price, int quantity)`
- `double getTotalPrice()`：單價 × 數量
- `void showBookInfo()`：印出（每行用 `System.out.println`）

```
Name: Java Programming
Unit Price: $450.0
Quantity: 2
Subtotal: $900.0
---------------------
```

最後一行是 21 個減號 `-`。

## Order

- `Order()`：預設建構元，一開始沒有任何書
- `void addItem(BookItem item)`：加入一筆
- `double getTotal()`：整張訂單的總金額
- `void showAll()`：依加入順序呼叫每筆的 `showBookInfo()`，最後印 `Total Order Amount: $<總金額>`

## 範例

加入 450×2、600×1、500×3 三筆之後，`getTotal()` 是 `3000.0`，`showAll()` 最後一行是 `Total Order Amount: $3000.0`。

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`（檔名是 Solution.java）。起始檔已經先放好空殼讓它能編譯，你要把 TODO 補完。
