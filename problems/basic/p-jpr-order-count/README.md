# 點餐次數統計

> 對應課程：Java 程式設計 · Practice 64　｜　`p-jpr-order-count`

使用者輸入一串以逗號分隔的商品名稱，把它們存進 Map：key 是商品名稱、value 是出現次數。最後**依第一次出現的順序**印出：

```
Order summary:
apple: 2
banana: 3
orange: 1
```

（要保留輸入順序，請用 `LinkedHashMap`。）提示文字：`Please enter order list: `。

## 範例

輸入（每行一筆）：

```
apple,banana,apple,orange,banana,banana
```

輸出：

```
Order summary:
apple: 2
banana: 3
orange: 1
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
