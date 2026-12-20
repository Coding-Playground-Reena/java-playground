# 待辦清單：新增任務

> 對應課程：Java 程式設計 · Practice 75　｜　`p-jpr-add-task`

清單一開始只有 `Finish homework`。寫方法 `add_task`（不回傳值），把新任務加進傳進來的清單（會改動原清單）。`main` 讀入兩行任務名稱，各呼叫一次 `add_task`，最後輸出：

```
Current to-do list: [Finish homework, Buy milk, Go jogging]
```

## 範例

輸入（每行一筆）：

```
Buy milk
Go jogging
```

輸出：

```
Current to-do list: [Finish homework, Buy milk, Go jogging]
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
