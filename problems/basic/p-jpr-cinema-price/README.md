# 電影院票價（含驗證）

> 對應課程：Java 程式設計 · Practice 47　｜　`p-jpr-cinema-price`

延伸上一題：一張票 250 元，買 **4 張以上（含 4 張）打 9 折**，算出每位觀眾的總金額並存入另一個陣列。輸入的票數不可為負值，輸入負數要輸出 `Invalid input. Please enter a non-negative number.` 並重新輸入該位觀眾。

輸出：

```
Audience 1 bought 3 tickets, Total = 750 dollar
...
Final totals = [750, 1125, 900, 0]
```

提示文字：`Enter number of audiences: `、`Please enter tickets for audience i: `（i 從 1 開始）。金額四捨五入到整數。

## 範例

輸入（每行一筆）：

```
4
3
-1
5
4
0
```

輸出：

```
Invalid input. Please enter a non-negative number.
Audience 1 bought 3 tickets, Total = 750 dollar
Audience 2 bought 5 tickets, Total = 1125 dollar
Audience 3 bought 4 tickets, Total = 900 dollar
Audience 4 bought 0 tickets, Total = 0 dollar
Final totals = [750, 1125, 900, 0]
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
