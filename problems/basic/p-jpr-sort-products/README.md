# 商品名稱排序

> 對應課程：Java 程式設計 · Practice 56　｜　`p-jpr-sort-products`

商品清單 `["iPhone", "AirPods", "MacBook", "iMac", "appleWatch"]`。不需輸入，建立新清單排序後輸出（**排序不分大小寫**），原清單不能被改動：

```
Sorted list(1): ["AirPods", "appleWatch", "iMac", "iPhone", "MacBook"]
Sorted list(2): ["MacBook", "iPhone", "iMac", "appleWatch", "AirPods"]
Sorted list(3): ["iPhone", "AirPods", "MacBook", "iMac", "appleWatch"]
```

(1) 升序、(2) 降序、(3) 原始清單。字串要加雙引號。

## 範例

輸出：

```
Sorted list(1): ["AirPods", "appleWatch", "iMac", "iPhone", "MacBook"]
Sorted list(2): ["MacBook", "iPhone", "iMac", "appleWatch", "AirPods"]
Sorted list(3): ["iPhone", "AirPods", "MacBook", "iMac", "appleWatch"]
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
