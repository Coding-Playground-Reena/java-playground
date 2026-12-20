# 提款機系統

> 對應課程：Java 程式設計 · Practice 35　｜　`p-jpr-atm`

簡易提款機，分兩階段：

**階段一：密碼驗證**（正確密碼 `1234`，最多 3 次）
- 成功：輸出 `Login successful`，進入階段二
- 錯誤而且還有機會：輸出 `Wrong password, X tries left`（X 是剩下的次數）
- 三次都錯：輸出 `Account locked` 並結束（最後一次錯誤不再印 tries left）

**階段二：提款**（初始餘額 1000）
- 反覆輸入提款金額：`0` → 輸出 `Transaction complete. Remaining balance: $<餘額>` 並結束
- 負數：`Invalid amount.`
- 超過餘額：`Insufficient funds.`
- 否則扣款，輸出 `Withdrawn $<金額>. Remaining balance: $<餘額>`

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter password: `），評分時提示文字會被忽略，只比對其餘輸出。
（提款金額的提示是 `Enter amount to withdraw: `）

## 範例

輸入（每行一筆）：

```
1111
0000
1234
500
600
-20
500
0
```

輸出：

```
Wrong password, 2 tries left
Wrong password, 1 tries left
Login successful
Withdrawn $500. Remaining balance: $500
Insufficient funds.
Invalid amount.
Withdrawn $500. Remaining balance: $0
Transaction complete. Remaining balance: $0
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
