# 兩組成績比較

> 對應課程：Java 程式設計 · Practice 51　｜　`p-jpr-score-groups`

輸入兩行，每行是用空白隔開的一組成績（`scores_A`、`scores_B`，各至少一個整數）。用 `ArrayList` 存放，分別算出總分、平均分（直接印 double）、最高分、最低分，並比較兩組是否完全相同：

```
scores_A = [80, 75, 90, 85, 100]
scores_B = [70, 75, 90, 85, 100]
Group A - Total: 430, Average: 86.0, Max: 100, Min: 75
Group B - Total: 420, Average: 84.0, Max: 100, Min: 70
Are both groups exactly the same? false
```

## 範例

輸入（每行一筆）：

```
80 75 90 85 100
70 75 90 85 100
```

輸出：

```
scores_A = [80, 75, 90, 85, 100]
scores_B = [70, 75, 90, 85, 100]
Group A - Total: 430, Average: 86.0, Max: 100, Min: 75
Group B - Total: 420, Average: 84.0, Max: 100, Min: 70
Are both groups exactly the same? false
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
