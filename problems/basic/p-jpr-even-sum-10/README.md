# 十次輸入的偶數總和

> 對應課程：Java 程式設計 · Practice 31　｜　`p-jpr-even-sum-10`

讓使用者輸入 10 次整數。每次輸入若是奇數，輸出 `Odd number skipped.` 並跳過、不加進總和。10 次輸入完成後輸出 `Total of even numbers: <偶數總和>`。（0 與負偶數也算偶數。）

提示文字要寫成 `Enter an integer (<第幾次>/10): `（評分時提示文字會被忽略）。

## 範例

輸入（每行一筆）：

```
4
7
10
-5
0
13
8
3
6
9
```

輸出：

```
Odd number skipped.
Odd number skipped.
Odd number skipped.
Odd number skipped.
Odd number skipped.
Total of even numbers: 28
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
