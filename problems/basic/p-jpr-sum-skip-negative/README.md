# 累加（跳過負數）

> 對應課程：Java 程式設計 · Practice 30　｜　`p-jpr-sum-skip-negative`

讓使用者反覆輸入數字，每輸入一個就加進總和：

- 輸入負數：輸出 `Negative numbers are not allowed. Try again.`，不加總、不結束
- 輸入 `0`：結束，輸出 `Total sum is: <總和>`

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter a positive number (0 to quit): `），評分時提示文字會被忽略，只比對其餘輸出。


## 範例

輸入（每行一筆）：

```
10
5
-3
8
0
```

輸出：

```
Negative numbers are not allowed. Try again.
Total sum is: 23
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
