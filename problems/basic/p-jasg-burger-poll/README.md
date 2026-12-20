# 漢堡店問卷調查

> 對應課程：Java 程式設計 · Assignment 09　｜　`p-jasg-burger-poll`

漢堡店想知道顧客喜歡哪些漢堡。每一行輸入一筆問卷：`姓名 漢堡名稱`（中間一個空白），直到輸入 `end` 結束（至少一筆）。

請輸出：

1. `Burger:`，下一行是**有得到票的漢堡**，由小到大排序後用 `ArrayList` 的格式印出（`[A, B, C]`）
2. `Popular:`，接著把**得票最多**的漢堡依名稱排序，每個漢堡輸出兩行：`漢堡名稱 得票人數`，以及投給它的人的**排序後姓名**（ArrayList 格式）

（票數以「不同的人」計算；測資不會有同一個人重複投同一種漢堡。）

## 範例

輸入（每行一筆）：

```
Eren ClassicCheese
Mikasa BaconCheese
Eren BaconCheese
Mikasa MushroomSwiss
Armin BBQRanch
Armin MushroomSwiss
Jean Western
Mikasa ClassicCheese
Connie Western
Sasha JalapenoPopper
Armin ClassicCheese
Sasha ClassicCheese
Connie BaconCheese
Sasha BaconCheese
Sasha MushroomSwiss
Eren BBQRanch
Sasha Western
Historia TeriyakiPineapple
Sasha BBQRanch
end
```

輸出：

```
Burger:
[BBQRanch, BaconCheese, ClassicCheese, JalapenoPopper, MushroomSwiss, TeriyakiPineapple, Western]
Popular:
BaconCheese 4
[Connie, Eren, Mikasa, Sasha]
ClassicCheese 4
[Armin, Eren, Mikasa, Sasha]
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
