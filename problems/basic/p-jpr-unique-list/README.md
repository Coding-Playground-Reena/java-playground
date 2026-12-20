# 去除重複並保留順序

> 對應課程：Java 程式設計 · Practice 71　｜　`p-jpr-unique-list`

寫一個方法 `static List<String> unique(List<String> input)`：去除重複、保留原順序。

輸入一行以空白隔開的字串，先印出原資料，再印出去重後的結果：

```
[tea, coffee, tea, milk, coffee]
[tea, coffee, milk]
```

## 範例

輸入（每行一筆）：

```
tea coffee tea milk coffee
```

輸出：

```
[tea, coffee, tea, milk, coffee]
[tea, coffee, milk]
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
