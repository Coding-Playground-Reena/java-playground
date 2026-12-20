# 咖啡訂單（輸入）

> 對應課程：Java 程式設計 · Practice 3　｜　`p-jpr-coffee-order`

宣告幾個變數表示一筆咖啡訂單，讓使用者輸入這些資訊，最後把訂單內容印出來。依序輸入四行：顧客名字（可能有空白）、咖啡種類（可能有空白）、數量（整數）、是否外帶（`true`／`false`）。

輸出：

```
== Order Detail ==
Customer Name: <名字>
Coffee Type: <種類>
Amount: <數量>
Take out? <true/false>
```

## 範例

輸入（每行一筆）：

```
Alice
Latte
2
true
```

輸出：

```
== Order Detail ==
Customer Name: Alice
Coffee Type: Latte
Amount: 2
Take out? true
```

> **提示文字**：輸入前想印什麼、有沒有印提示都可以，評分只看輸出的**最後幾行**。
> **結果輸出**：文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
