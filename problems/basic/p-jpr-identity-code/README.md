# 身份碼解析

> 對應課程：Java 程式設計 · Practice 39　｜　`p-jpr-identity-code`

讀入一組身份碼（例如 `A20250726Z`），依規則解析：

- 第 1 個字元是身份類型：`A` 是 `Normal User`，`B` 是 `Administrator`
- 中間 8 碼是註冊日期（`yyyyMMdd`）
- 最後 1 個字元是驗證碼

輸出：

```
Account Type: <Normal User 或 Administrator>
Register Date: <yyyy-MM-dd>
Verify Code: <驗證碼>
```

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Please input your identity code: `），評分時提示文字會被忽略，只比對其餘輸出。


## 範例

輸入（每行一筆）：

```
A20250726Z
```

輸出：

```
Account Type: Normal User
Register Date: 2025-07-26
Verify Code: Z
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
