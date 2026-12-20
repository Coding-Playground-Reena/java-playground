# 銀行轉帳（主動拋出例外）

> 對應課程：Java 程式設計 · Practice 81　｜　`p-jpr-bank-transfer`

帳戶餘額 `balance = 5000`。反覆讀入轉帳金額 `amount`（整數）：

- `amount <= 0`：`throw new IllegalArgumentException`，`catch` 後印 `Invalid amount.`
- `amount` 大於餘額：`throw new ArithmeticException`，`catch` 後印 `Insufficient balance.`
- 否則印 `Transfer successful.` 與 `Remaining balance: <餘額>`，**程式結束**

失敗就再讀下一個金額。提示文字：`Enter transfer amount: `（評分時會被忽略）。

## 範例

輸入（每行一筆）：

```
-100
6000
1500
```

輸出：

```
Invalid amount.
Insufficient balance.
Transfer successful.
Remaining balance: 3500
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
