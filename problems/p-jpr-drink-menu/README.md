# 飲料點餐（switch）

> 對應課程：Java 程式設計 · Practice 15　｜　`p-jpr-drink-menu`

讓使用者輸入一個數字代碼選飲料，輸出名稱與價格，**請用 `switch`**：

| 代碼 | 飲料 | 價格 |
|---|---|---|
| 1 | Cola | 30 |
| 2 | Green Tea | 25 |
| 3 | Coffee | 40 |

輸出 `You chose <飲料>, and the price is <價格>.`；其他代碼輸出 `Invalid Input!`。

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Please input a number: `），評分時提示文字會被忽略，只比對其餘輸出。

> 是否使用 `switch` 由老師或 AI 審查判斷，評分只看輸出。

## 範例

輸入（每行一筆）：

```
2
```

輸出：

```
You chose Green Tea, and the price is 25.
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
