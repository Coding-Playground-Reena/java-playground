# 早午餐訂單清單

> 對應課程：Java 程式設計 · Practice 52　｜　`p-jpr-order-list`

初始訂單 `order_list = ["toast", "coffee", "egg"]`。輸入兩行：第一行是新客人點的餐點，第二行是要從清單移除的餐點名稱。依序操作：

1. 把新餐點加到最後
2. 把 `juice` 加到最前面
3. 第 3 項餐點缺貨，移除它
4. 第 2 項餐點被取消，移除並輸出 `Removed item: <名稱>`
5. 移除第二行指定的餐點（只移除第一個出現的）；不在清單中就輸出 `Delete Error`，程式不要出錯

輸出順序：

```
Ordered item: <新餐點>
Removed item: <第 2 項的名稱>
[Delete Error]   ← 只有第 5 步失敗時才有
Current order list: [<清單>]
Total items: <數量>
```

## 範例

輸入（每行一筆）：

```
salad
coffee
```

輸出：

```
Ordered item: salad
Removed item: toast
Delete Error
Current order list: [juice, egg, salad]
Total items: 3
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
