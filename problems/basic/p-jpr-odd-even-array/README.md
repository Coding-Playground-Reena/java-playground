# 陣列中的奇偶數

> 對應課程：Java 程式設計 · Practice 45　｜　`p-jpr-odd-even-array`

輸入整數 n（陣列長度），再輸入 n 個整數（每行一個）。輸出：

```
array: [<陣列內容>]
<k> odd numbers, and <m> even numbers
maximum odd number: <奇數最大值>
maximum even number: <偶數最大值>
```

測資一定同時有奇數和偶數（負數與 0 也要正確判斷奇偶）。

## 範例

輸入（每行一筆）：

```
7
15
8
21
6
33
10
4
```

輸出：

```
array: [15, 8, 21, 6, 33, 10, 4]
3 odd numbers, and 4 even numbers
maximum odd number: 33
maximum even number: 10
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
