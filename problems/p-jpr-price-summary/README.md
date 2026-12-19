# 商品總價與平均

> 對應課程：Java 程式設計 · Practice 5　｜　`p-jpr-price-summary`

讓使用者輸入三個商品的價格（整數，用空白或換行隔開都可能），計算並輸出：

```
Total Price: <總價>
Average Price: <平均價格，保留兩位小數>
```

保留小數可以用 `String.format("%.2f", 數值)`。

## 範例

輸入（每行一筆）：

```
100 250 150
```

輸出：

```
Total Price: 500
Average Price: 166.67
```

> 評分只看輸出的**最後幾行**，所以輸入前想印提示文字都可以。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
