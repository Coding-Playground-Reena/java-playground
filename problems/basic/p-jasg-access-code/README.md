# 安全機關門

> 對應課程：Java 程式設計 · Assignment 05　｜　`p-jasg-access-code`

秘密特務要進入實驗室，必須猜中通行碼 `42`，**最多可以猜 3 次**。每次猜之前，先顯示提示 `Please guess the access code:`（印出後再讀輸入；評分時提示文字會被忽略），輸入一個整數：

- 猜錯（還有機會）：輸出 `Incorrect code. Try again.`
- 猜中：輸出 `Access granted. Welcome, agent.`，程式結束
- 第三次還是猜錯：輸出 `Access denied. Security lockdown initiated.`，程式結束（這時**不要**再印 Incorrect）

## 範例

輸入（每行一筆）：

```
20
33
42
```

輸出：

```
Incorrect code. Try again.
Incorrect code. Try again.
Access granted. Welcome, agent.
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
