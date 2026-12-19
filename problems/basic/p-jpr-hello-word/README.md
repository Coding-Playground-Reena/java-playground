# 字串比對：hello

> 對應課程：Java 程式設計 · Practice 12　｜　`p-jpr-hello-word`

讓使用者輸入一個單字。如果是 `hello`（**區分大小寫**）就輸出 `You said hello!`，否則輸出 `Wrong word.`。

> 比較字串內容要用 `equals()`，不要用 `==`。

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Enter a word: `），評分時提示文字會被忽略，只比對其餘輸出。


## 範例

輸入（每行一筆）：

```
hello
```

輸出：

```
You said hello!
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
