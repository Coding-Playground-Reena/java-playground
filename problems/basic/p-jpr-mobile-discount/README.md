# 行動支付折扣

> 對應課程：Java 程式設計 · Practice 16　｜　`p-jpr-mobile-discount`

超商收銀員要判斷顧客是否享有折扣：行動支付（Mobile Pay）打 9 折，其他付款方式（現金、信用卡…）不打折。

依序輸入商品價格（整數）、是否使用行動支付（`true`／`false`），輸出：

```
Payment Type: <Mobile Pay 或 Other>
Actual Price: <實付金額> dollars
```

9 折的金額四捨五入到整數。

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Product Price: `），評分時提示文字會被忽略，只比對其餘輸出。
（第二個提示是 `Mobile Payment? `）

## 範例

輸入（每行一筆）：

```
1000
true
```

輸出：

```
Payment Type: Mobile Pay
Actual Price: 900 dollars
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
