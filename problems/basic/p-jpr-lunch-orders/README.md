# 午餐訂餐統計（null）

> 對應課程：Java 程式設計 · Practice 57　｜　`p-jpr-lunch-orders`

輸入一行以空白隔開的訂餐狀態：`true`（已訂）、`false`（沒訂）、`null`（尚未填寫）。用 `ArrayList<Boolean>` 存放（`null` 就存 `null`），輸出：

```
Missing responses at index: 1, 4
Ordered lunch: 3
Did not order lunch: 2
No response: 2
```

索引從 0 開始；沒有缺漏時印 `Missing responses at index: none`。

## 範例

輸入（每行一筆）：

```
true null false true null true false
```

輸出：

```
Missing responses at index: 1, 4
Ordered lunch: 3
Did not order lunch: 2
No response: 2
```

> **輸出要完全一致**：這題連提示文字、標點、空格、換行都會逐字比對，請照範例輸出。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
