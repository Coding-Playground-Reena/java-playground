# 簡易計算機（錯誤處理）

> 對應課程：Java 程式設計 · Practice 80　｜　`p-jpr-safe-division`

程式內有 `data = [10, 20, 30, 40, 50]`。先輸入索引 `index`、再輸入除數 `divisor`（各一行），印出 `data[index] / divisor`（整數除法）。不論成功或失敗，最後都要印 `Program finished.`。**程式不可以因為輸入錯誤而崩潰**，錯誤時改印下面的訊息（只印一種，依序檢查）：

1. 任何一個輸入不是整數：`Error: please enter integers.`
2. 索引超出範圍（小於 0 或 ≥ 5）：`Error: index out of range.`
3. 除數是 0：`Error: cannot divide by zero.`

提示文字：`Enter index: `、`Enter divisor: `（評分時會被忽略）。

## 範例

輸入（每行一筆）：

```
2
5
```

輸出：

```
6
Program finished.
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
