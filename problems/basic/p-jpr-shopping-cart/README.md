# 購物車（加入或移除）

> 對應課程：Java 程式設計 · Practice 55　｜　`p-jpr-shopping-cart`

從空的購物清單開始，連續輸入 5 次商品名稱：還不在清單裡就加到最後，已經在清單裡就移除。最後輸出：

```
Final shopping cart: ["milk"]
Total 1 product(s).
```

清單內容要把每個商品用雙引號包起來、以 `, ` 隔開；空清單印 `[]`。提示文字：`Please input product i: `（i 從 1 開始）。

## 範例

輸入（每行一筆）：

```
apple
banana
apple
milk
banana
```

輸出：

```
Final shopping cart: ["milk"]
Total 1 product(s).
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
