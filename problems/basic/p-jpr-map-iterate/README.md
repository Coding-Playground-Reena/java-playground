# 走訪 Map

> 對應課程：Java 程式設計 · Practice 67　｜　`p-jpr-map-iterate`

建立一個 `LinkedHashMap<String, Integer>`（key 是學生姓名、value 是分數），依序放入 Alice: 90、Bob: 75、Charlie: 82、Diana: 95。走訪整個 Map，依放入順序輸出每位學生的姓名與分數（不需輸入）：

```
Alice : 90
Bob : 75
Charlie : 82
Diana : 95
```

## 範例

輸出：

```
Alice : 90
Bob : 75
Charlie : 82
Diana : 95
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
