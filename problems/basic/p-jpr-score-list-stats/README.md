# 成績清單統計

> 對應課程：Java 程式設計 · Practice 54　｜　`p-jpr-score-list-stats`

輸入以逗號分隔的多筆成績（如 `85, 70, 90, 40, 100`，逗號後可能有空白），轉成整數的 `ArrayList`，輸出：

```
Scores entered: [85, 70, 90, 40, 100]
Score: 85
...（每個成績一行）
Total: 385
Average: 77.0
Pass count: 4
Fail count: 1
```

及格＝60 分以上；平均直接印 double。提示文字：`Please input students’ score: `（注意是 ’ 這個彎引號）。

## 範例

輸入（每行一筆）：

```
85, 70, 90, 40, 100
```

輸出：

```
Scores entered: [85, 70, 90, 40, 100]
Score: 85
Score: 70
Score: 90
Score: 40
Score: 100
Total: 385
Average: 77.0
Pass count: 4
Fail count: 1
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
