# 班級平均與全校最高低分

> 對應課程：Java 程式設計 · Practice 50-2　｜　`p-jpr-class-averages`

某高中有 4 個班級，各班人數不同。不需輸入，資料固定：

```
Class 1: 78 85 92 74 88
Class 2: 90 81 77 95
Class 3: 65 72 70 68 75
Class 4: 88 94 91
```

用二維陣列存放，計算每班的平均成績存入一維陣列，找出全校最高分與最低分，輸出：

```
Average score for each class: [83.4, 85.75, 70.0, 91.0]
Highest score: 95
Lowest score: 65
```

（平均直接用 double 印出。）

## 範例

輸出：

```
Average score for each class: [83.4, 85.75, 70.0, 91.0]
Highest score: 95
Lowest score: 65
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
