# 魔法水晶球

> 對應課程：Java 程式設計 · Assignment 01　｜　`p-jasg-crystal-ball`

見習魔法師要啟動預言水晶球，需要先問來訪者三件事：**名字、年齡、最愛的事物**（每項各一行輸入，都用字串處理）。

之後水晶球會顯示預言：

`In a distant future, the adventurer named <名字>, at the age of <年齡>, will change the fate of the world through their love for <興趣>.`

年齡直接當文字使用即可，原樣放進句子裡。

## 範例

輸入（每行一筆）：

```
Alice
16
Programming
```

輸出：

```
In a distant future, the adventurer named Alice, at the age of 16, will change the fate of the world through their love for Programming.
```

> **提示文字**：輸入前想印什麼、有沒有印提示都可以，評分只看輸出的**最後幾行**。
> **結果輸出**：文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
