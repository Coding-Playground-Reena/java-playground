# 陣列轉 ArrayList 並排序

> 對應課程：Java 程式設計 · Practice 58　｜　`p-jpr-array-to-list`

輸入一行以空白隔開的整數，存成陣列；用 `for` 迴圈轉成 `ArrayList`，由小到大排序後輸出：

```
Original scores (array): [88, 95, 70, 100, 66, 45, 82]
Sorted scores (arraylist): [45, 66, 70, 82, 88, 95, 100]
```

## 範例

輸入（每行一筆）：

```
88 95 70 100 66 45 82
```

輸出：

```
Original scores (array): [88, 95, 70, 100, 66, 45, 82]
Sorted scores (arraylist): [45, 66, 70, 82, 88, 95, 100]
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
