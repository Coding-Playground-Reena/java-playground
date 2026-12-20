# 旅館入住率（三維陣列）

> 對應課程：Java 程式設計 · Practice 50-3　｜　`p-jpr-hotel-rooms`

某旅館有 3 棟大樓、每棟 4 層、每層 5 間房（1＝已入住、0＝空房）。不需輸入，資料固定（見 starter 附的陣列）：

```java
int[][][] rooms = {
  { {1,0,1,1,0}, {1,1,1,0,1}, {0,0,1,1,1}, {1,1,0,0,1} },
  { {1,1,0,1,1}, {0,1,1,1,0}, {1,0,1,1,1}, {1,1,1,0,1} },
  { {0,1,1,1,0}, {1,1,1,1,1}, {1,0,1,0,1}, {1,1,1,1,1} }
};
```

輸出每棟大樓的入住數、每層樓的入住率，以及入住率最高的樓層（**同率取最後出現的**）：

```
Total occupied rooms per building: [13, 15, 16]
Occupancy rate for each floor:
Building 1 - Floor 1: 60.00%
...
The floor with the highest occupancy rate: Building 3, Floor 4 (100.00%)
```

## 範例

輸出：

```
Total occupied rooms per building: [13, 15, 16]
Occupancy rate for each floor:
Building 1 - Floor 1: 60.00%
Building 1 - Floor 2: 80.00%
Building 1 - Floor 3: 60.00%
Building 1 - Floor 4: 60.00%
Building 2 - Floor 1: 80.00%
Building 2 - Floor 2: 60.00%
Building 2 - Floor 3: 80.00%
Building 2 - Floor 4: 80.00%
Building 3 - Floor 1: 60.00%
Building 3 - Floor 2: 100.00%
Building 3 - Floor 3: 60.00%
Building 3 - Floor 4: 100.00%
The floor with the highest occupancy rate: Building 3, Floor 4 (100.00%)
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
