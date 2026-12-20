# 書店結帳（逐步精煉）

> 對應課程：Java 程式設計 · Practice 79　｜　`p-jpr-checkout`

用「逐步精煉」拆成幾個方法：`static int checkout(int[] prices, int[] quantities)` 只呼叫下面這些方法，再一個一個完成它們：

- `subtotal()`：單價 × 數量的總和
- `discount()`：小計滿 1000 回傳折扣金額（10%，取整數），否則 0
- `shippingFee()`：小計未滿 1000 運費 80，否則 0

輸入第一行是訂單數 n；每筆訂單兩行：單價（空白隔開）、數量（空白隔開）。依序（訂單名稱是 A、B、C…）輸出：

```
=== Order A ===
Subtotal: 1200
Discount: 120
Shipping: 0
Total: 1080
```

（`Total` = 小計 − 折扣 + 運費，由 `checkout` 回傳；明細在 `checkout` 裡印出。）

## 範例

輸入（每行一筆）：

```
2
450 300
2 1
200 150
1 2
```

輸出：

```
=== Order A ===
Subtotal: 1200
Discount: 120
Shipping: 0
Total: 1080
=== Order B ===
Subtotal: 500
Discount: 0
Shipping: 80
Total: 580
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
