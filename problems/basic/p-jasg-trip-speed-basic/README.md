# 行程速度（基本）

> 對應課程：Java 程式設計 · Assignment 02（無比較版）　｜　`p-jasg-trip-speed-basic`

依序輸入三行數字：**行駛距離（公里）、花費時間（小時）、道路速限（公里／小時）**。請把輸入轉成 `double`，輸出行駛距離、花費時間與平均速度（距離 ÷ 時間）：

```
Distance traveled: <距離> km
Time spent: <時間> hours
Average speed: <平均速度> km/h
```

這一版不需要用到速限。

## 範例

輸入（每行一筆）：

```
150
2
80
```

輸出：

```
Distance traveled: 150.0 km
Time spent: 2.0 hours
Average speed: 75.0 km/h
```

> 評分只看輸出的**最後幾行**，所以輸入前想印提示文字都可以。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
