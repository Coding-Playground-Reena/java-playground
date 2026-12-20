# 分店滿意度（二維陣列轉 ArrayList）

> 對應課程：Java 程式設計 · Practice 59　｜　`p-jpr-branch-satisfaction`

三間分店各回收 4 筆 1~5 分的問卷。輸入 3 行，每行 4 個整數（空白隔開）。把二維陣列轉成 `ArrayList<int[]>` 命名為 `score_list`，算每間分店平均（直接印 double），找出平均最高的分店（同分取編號小的）：

```
Branch 1 average score: 3.5
Branch 2 average score: 4.5
Branch 3 average score: 3.0
Best performing branch: Branch 2
```

## 範例

輸入（每行一筆）：

```
4 3 5 2
5 4 4 5
3 2 3 4
```

輸出：

```
Branch 1 average score: 3.5
Branch 2 average score: 4.5
Branch 3 average score: 3.0
Best performing branch: Branch 2
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
