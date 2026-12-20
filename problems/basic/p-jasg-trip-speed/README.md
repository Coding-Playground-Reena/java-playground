# 行程速度與速限

> 對應課程：Java 程式設計 · Assignment 02　｜　`p-jasg-trip-speed`

依序輸入三行：**行駛距離（公里）、花費時間（小時）、道路速限（公里／小時）**，都轉成 `double`。先輸出距離、時間與平均速度（距離 ÷ 時間），再用平均速度和速限做三個比較，輸出布林值（`true`／`false`）：

```
Distance traveled: <距離> km
Time spent: <時間> hours
Average speed: <平均速度> km/h
Is average speed greater than speed limit? <true/false>
Is average speed equal to speed limit? <true/false>
Is average speed less than speed limit? <true/false>
```

## 範例

輸入（每行一筆）：

```
150.0
2.0
80.0
```

輸出：

```
Distance traveled: 150.0 km
Time spent: 2.0 hours
Average speed: 75.0 km/h
Is average speed greater than speed limit? false
Is average speed equal to speed limit? false
Is average speed less than speed limit? true
```

> **提示文字**：輸入前想印什麼、有沒有印提示都可以，評分只看輸出的**最後幾行**。
> **結果輸出**：文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
