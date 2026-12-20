# 留言檔

> 對應課程：Java 程式設計 · Practice 84　｜　`p-jpr-message-file`

1. 讀入一句留言（一行），寫進檔案 `message.txt`，印 `Your message has been saved.`
2. 印 `--- Reading from file ---`，再打開 `message.txt` 讀出內容印在螢幕上

```
Your message has been saved.
--- Reading from file ---
Hello Java!
```

提示文字：`Please enter your message: `（評分時會被忽略）。

## 範例

輸入（每行一筆）：

```
Hello Java!
```

輸出：

```
Your message has been saved.
--- Reading from file ---
Hello Java!
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
