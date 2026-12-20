# 後退還是左轉

> 對應課程：Java 程式設計 · Assignment 08　｜　`p-jasg-brothers`

Will 和 Peter 兩兄弟站在座標平面上：x 軸正向是東、y 軸正向是北，**兩人都從 (0, 0) 出發、面向北方**。

第一行輸入 Will 的指令字串、第二行輸入 Peter 的指令字串，只含 `B` 與 `R`，依序執行：

- `B`：**朝背後方向**退一步（面向哪邊就往反方向走一格）
- `R`：原地**逆時針**轉 90 度，位置不變（北→西→南→東→北…）

請記錄每個人走過的位置：起點，以及每次 `B` 之後的位置（每個位置是一個 `int[]`，放進 `ArrayList`）。輸出：

```
Will is at [<x>,<y>].
Peter is at [<x>,<y>].
Will's path: <路徑>
Peter's path: <路徑>
Will's distance from origin: <|x|+|y|>
Peter's distance from origin: <|x|+|y|>
```

`is at` 的座標逗號後沒有空白（`[1,-2]`）；路徑要印成 `[[0, 0], [0, -1], [1, -2]]`（每個點是 `[x, y]`，逗號後有一個空白）。

## 範例

輸入（每行一筆）：

```
BRBBB
BRRRBBRRRBRBRBB
```

輸出：

```
Will is at [3,-1].
Peter is at [-3,-2].
Will's path: [[0, 0], [0, -1], [1, -1], [2, -1], [3, -1]]
Peter's path: [[0, 0], [0, -1], [-1, -1], [-2, -1], [-2, 0], [-3, 0], [-3, -1], [-3, -2]]
Will's distance from origin: 4
Peter's distance from origin: 5
```

> **提示文字**：輸入前想印什麼、有沒有印提示都可以，評分只看輸出的**最後幾行**。
> **結果輸出**：文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
