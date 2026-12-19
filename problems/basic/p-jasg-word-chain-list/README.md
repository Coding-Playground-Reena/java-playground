# 接龍問題（ArrayList）

> 對應課程：Java 程式設計 · Assignment 07（follow-up）　｜　`p-jasg-word-chain-list`

題目和「接龍問題」完全相同，差別是**請把字串放進 `ArrayList<String>`** 再判斷。

輸入整數 N（1 ≤ N ≤ 10），接著輸入 N 個字串。每個字串的第一個字元要等於前一個字串的最後一個字元，最後一個字串的最後一個字元要等於第一個字串的第一個字元。成功輸出 `Success!`，否則輸出 `Fail!`。

> 評分只看輸出；是否真的用了 ArrayList 由老師或 AI 審查判斷。

## 範例

輸入（每行一筆）：

```
5
test
template
element
terrible
estimate
```

輸出：

```
Fail!
```

> 評分只看輸出的**最後幾行**，所以輸入前想印提示文字都可以。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
