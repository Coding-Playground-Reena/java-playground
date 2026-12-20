# 電影院購票統計

> 對應課程：Java 程式設計 · Practice 46　｜　`p-jpr-cinema-tickets`

輸入整數 n（觀眾人數），再輸入每位觀眾買的票數（每行一個，建立整數陣列 `tickets`）。輸出：

```
Total tickets sold: <總張數>
Number of audiences who bought 3 or more tickets: <買 3 張以上（含）的人數>
Audience 1 bought 2 tickets.
Audience 2 bought 4 tickets.
...
```

（即使只買 1 張也寫 `tickets`。）

## 範例

輸入（每行一筆）：

```
5
2
4
1
3
2
```

輸出：

```
Total tickets sold: 12
Number of audiences who bought 3 or more tickets: 2
Audience 1 bought 2 tickets.
Audience 2 bought 4 tickets.
Audience 3 bought 1 tickets.
Audience 4 bought 3 tickets.
Audience 5 bought 2 tickets.
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
