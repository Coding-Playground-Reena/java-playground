# 型別轉換

> 對應課程：Java 程式設計 · Practice 4　｜　`p-jpr-type-conversion`

讓使用者輸入一些資訊（**全部以字串輸入**），在程式中轉成對應的型別，再做簡單運算或輸出。依序輸入三行：年齡（轉成 `int`）、體溫（轉成 `double`）、是否感冒（轉成 `boolean`）。

輸出：

```
== Data Type Conversion Result ==
Age next year: <年齡 + 1>
Your body temperature: <體溫>
Are you sick? <true/false>
```

## 範例

輸入（每行一筆）：

```
25
36.7
false
```

輸出：

```
== Data Type Conversion Result ==
Age next year: 26
Your body temperature: 36.7
Are you sick? false
```

> **提示文字**：輸入前想印什麼、有沒有印提示都可以，評分只看輸出的**最後幾行**。
> **結果輸出**：文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
