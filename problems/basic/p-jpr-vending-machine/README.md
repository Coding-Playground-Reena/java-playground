# 智慧販賣機

> 對應課程：Java 程式設計 · Practice 14　｜　`p-jpr-vending-machine`

模擬智慧販賣機：先輸入飲料代碼，再輸入投入的金額（整數）。

| 代碼 | 飲料 | 價格 |
|---|---|---|
| A1 | Water | 20 |
| B2 | Soda | 35 |
| C3 | Juice | 45 |

- 代碼不存在：輸出 `Invalid drink code. Please try again.`
- 代碼存在：輸出

```
You selected: <飲料>
Price: <價格> TWD
Inserted: <投入金額> TWD
```

  然後金額夠就輸出 `Change: <找零> TWD` 和 `Thank you for your purchase!`；不夠輸出 `Insufficient funds. You need <差額> more TWD.`

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter drink code: `），評分時提示文字會被忽略，只比對其餘輸出。
（金額的提示是 `Insert money: `）

## 範例

輸入（每行一筆）：

```
B2
50
```

輸出：

```
You selected: Soda
Price: 35 TWD
Inserted: 50 TWD
Change: 15 TWD
Thank you for your purchase!
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
