# 密碼輸入（五次，遞增等待）

> 對應課程：Java 程式設計 · Practice 33　｜　`p-jpr-password-5-tries`

使用者有 5 次輸入機會，正確密碼是 `admin`：

- 輸入正確：輸出 `Access granted` 並結束
- 每輸入錯誤一次，輸出 `Wrong password, please wait X seconds...`（X 是目前累計的錯誤次數，1、2、3…；不需要真的等待）
- 錯 5 次：再輸出 `Access denied`

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter password: `），評分時提示文字會被忽略，只比對其餘輸出。


## 範例

輸入（每行一筆）：

```
1234
abc
admin
```

輸出：

```
Wrong password, please wait 1 seconds...
Wrong password, please wait 2 seconds...
Access granted
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
