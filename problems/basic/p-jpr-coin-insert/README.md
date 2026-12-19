# 投幣到 20 元

> 對應課程：Java 程式設計 · Practice 34　｜　`p-jpr-coin-insert`

簡易投幣程式：每次輸入投入的金額，只能是 1、5、10；不是這三種就輸出 `Invalid coin.` 並重新輸入（不算一次投幣）。累積金額**達到或超過** 20 元就停止，輸出：

```
Total amount: <總金額>
Coins inserted: <投入次數>
```

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Insert coin (1, 5, 10): `），評分時提示文字會被忽略，只比對其餘輸出。


## 範例

輸入（每行一筆）：

```
3
5
10
5
```

輸出：

```
Invalid coin.
Total amount: 20
Coins inserted: 3
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
