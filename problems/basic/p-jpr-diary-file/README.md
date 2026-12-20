# 日記系統

> 對應課程：Java 程式設計 · Practice 85　｜　`p-jpr-diary-file`

（不需輸入）依序：

1. 建立 `diary.txt`，寫入一行 `Day 1: Today I learned Java file write mode.`，讀出內容並印出
2. **追加**一行 `Day 2: Today I practiced append mode.`
3. 在**開頭插入**一行 `=== My Diary ===`，再讀出整份檔案並印出

```
Day 1: Today I learned Java file write mode.
=== My Diary ===
Day 1: Today I learned Java file write mode.
Day 2: Today I practiced append mode.
```

## 範例

輸出：

```
Day 1: Today I learned Java file write mode.
=== My Diary ===
Day 1: Today I learned Java file write mode.
Day 2: Today I practiced append mode.
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
