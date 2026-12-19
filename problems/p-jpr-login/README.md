# 登入驗證

> 對應課程：Java 程式設計 · Practice 13　｜　`p-jpr-login`

模擬簡單的登入驗證。系統帳號是 `admin`、密碼是 `Secret123`（都區分大小寫）。讓使用者輸入帳號與密碼（各一行），輸出三種結果之一：

- 帳號不對：`Username not found.`
- 帳號對、密碼不對：`Incorrect password.`
- 都對：`Login successful.`

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter username: `），評分時提示文字會被忽略，只比對其餘輸出。
（密碼的提示是 `Enter password: `）

## 範例

輸入（每行一筆）：

```
admin
Secret123
```

輸出：

```
Login successful.
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
