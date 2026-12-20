# 學生選課系統

> 對應課程：Java 程式設計 · Practice 70　｜　`p-jpr-course-system`

資料：課程清單 `CS101 - Programming`、`MA101 - Calculus`、`PH101 - Physics`；學生選課（依序）`Alice: CS101, MA101`、`Bob: PH101`、`Charlie: CS101, PH101`（學生用 `LinkedHashMap` 存放）。反覆讀入選項 1～5：

1. 顯示所有課程：先印 `Course List:`，再每行 `課號 - 課名`
2. 查詢學生：輸入姓名；印 `<姓名>'s courses:`，再列出每門課 `課號 - 課名`；找不到學生印 `Student not found.`
3. 新增學生：輸入姓名，再輸入以逗號隔開的課號（可能有空白）
4. 查詢選課學生：輸入課號；印 `Students enrolled in <課號> - <課名>:`，再每行 `- <姓名>`（依加入順序）；課號不存在印 `Course not found.`
5. 離開：印 `Program Exit`

選單文字與各提示文字（`Enter your choice (1-5): `、`Enter the student's name: `、`Enter new student name: `、`Enter course codes separated by commas: `、`Enter the course code: `）評分時會被忽略。測資裡新增學生的課號都存在於課程清單。

## 範例

輸入（每行一筆）：

```
1
5
```

輸出：

```
Course List:
CS101 - Programming
MA101 - Calculus
PH101 - Physics
Program Exit
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
