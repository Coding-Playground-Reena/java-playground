# 玩家分數管理

> 對應課程：Java 程式設計 · Practice 68　｜　`p-jpr-player-scores`

用 `LinkedHashMap<String, Integer>` 管理玩家分數，反覆讀入選項 1～5：

1. **新增或修改**：輸入玩家名與分數；玩家已存在就改分數
2. **刪除特定玩家**：輸入玩家名；存在就刪除並印 `<name> has been removed. Score was: <分數>`，不存在印 `Player not found. Cannot remove.`
3. **刪除最後一筆**：刪除最後加入的玩家，印同樣格式的訊息；沒有資料時印 `No data in dictionary.`
4. **顯示全部**：印 `All player records: {Amy=1350, Bob=950}`（直接印 map）
5. **離開**：印 `Exiting program. Goodbye.` 並結束

提示文字：`Enter your choice (1-5): `、`Enter player name: `、`Enter score: `、`Enter player name to remove: `（評分時會被忽略）。選項以外的數字不會出現在測資裡。

> 修改既有玩家的分數，不會改變他在 map 裡的順序。

## 範例

輸入（每行一筆）：

```
1
Amy
1200
1
Bob
950
1
Amy
1350
4
2
Bob
2
Tom
3
3
5
```

輸出：

```
All player records: {Amy=1350, Bob=950}
Bob has been removed. Score was: 950
Player not found. Cannot remove.
Amy has been removed. Score was: 1350
No data in dictionary.
Exiting program. Goodbye.
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
