# 註冊資料驗證

> 對應課程：Java 程式設計 · Practice 48　｜　`p-jpr-register-validate`

讓使用者在同一行輸入姓名與 Email，用逗號隔開（前後可能有空白）。

- 姓名去掉前後空白後是空字串：輸出 `Name cannot be empty`
- Email 去掉前後空白後，沒有同時包含 `@` 和 `.`：輸出 `Invalid Email`
- 都通過：輸出兩行

```
Welcome, <姓名>
Your email is: <Email>
```

姓名有問題就只印姓名的錯誤。提示文字：`Please input your name and email: `。

## 範例

輸入（每行一筆）：

```
 Alice, alice@gmail.com 
```

輸出：

```
Welcome, Alice
Your email is: alice@gmail.com
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
