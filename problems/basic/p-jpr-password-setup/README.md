# 帳號與密碼設定

> 對應課程：Java 程式設計 · Practice 40　｜　`p-jpr-password-setup`

簡單的登入流程：先輸入帳號，再設定密碼。

**帳號**：必須以 `user_` 開頭，否則輸出 `Username Error` 並結束。

**密碼**：長度至少 8。太短輸出 `Password too short. Try again.`，然後再輸入一次（提示是 `Set your password again: `）；第二次還是太短就輸出 `Password Setup Failed` 並結束。

**成功**時輸出：

```
Password Setup Success
Welcome <使用者名稱（去掉 user_）>
Your password is <遮罩後的密碼>
```

遮罩：密碼的前 6 個字元換成 `*`，其餘照原樣顯示（`abc12345` → `******45`）。

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter your username: `），評分時提示文字會被忽略，只比對其餘輸出。
（第一次設定密碼的提示是 `Set your password: `）

## 範例

輸入（每行一筆）：

```
admin_sam
```

輸出：

```
Username Error
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
