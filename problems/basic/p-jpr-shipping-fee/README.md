# 物流運費估算

> 對應課程：Java 程式設計 · Practice 63　｜　`p-jpr-shipping-fee`

估算單筆訂單的運費。依序輸入 14 個數字（用空白或換行隔開）：取件座標 `x1 y1`、配送座標 `x2 y2`、實重 `w`（kg）、尺寸 `L W H`（cm）、材積重除數 `div`、費率 `rateKm`（元/公里）與 `rateKg`（元/公斤）、折扣 `discount`、金額下限 `minFee` 與上限 `maxFee`。

1. 直線距離 `dist` = 兩點距離（平方 → 相加 → 開根）
2. 材積重 `volW = L*W*H/div`（小數除法），計費重量 `billW` = 材積重與實重中較大的
3. 小計 = `dist * rateKm + billW * rateKg`，乘上 `(1 - discount)`，限制在 `minFee ~ maxFee` 之間，最後**去掉小數**（整元）

輸出：

```
dist = 19.08
billW = 7.35
finalPrice = 330
```

`dist` 與 `billW` 印到小數點後 2 位。

## 範例

輸入（每行一筆）：

```
12.7 3.4 25.1 17.9 3.26 45 35 28 6000 12 20 0.12 120 10000
```

輸出：

```
dist = 19.08
billW = 7.35
finalPrice = 330
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
