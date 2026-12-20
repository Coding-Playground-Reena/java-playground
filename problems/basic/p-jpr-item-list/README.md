# 商品清單清理

> 對應課程：Java 程式設計 · Practice 49　｜　`p-jpr-item-list`

輸入一串以逗號分隔的商品清單（可能有多餘空白與空項目），先去除整體前後空白、拆成陣列，再把每個項目去掉前後空白，空字串視為無效。輸出：

```
Valid items:
- apple
- banana
```

每個有效商品一行；沒有有效商品時只印 `Valid items:`。提示文字：`Please input item list: `。

## 範例

輸入（每行一筆）：

```
   apple, banana, , orange ,, 
```

輸出：

```
Valid items:
- apple
- banana
- orange
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
