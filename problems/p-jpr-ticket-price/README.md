# 遊樂園票價

> 對應課程：Java 程式設計 · Practice 18　｜　`p-jpr-ticket-price`

依年齡與是否為學生決定門票：

- 未滿 12 歲：兒童票 50 元（不論是否學生）
- 12 歲以上、是學生：學生票 100 元
- 12 歲以上、不是學生：全票 200 元

依序輸入年齡（整數）、是否為學生（`true`／`false`），輸出 `<票種>: <金額> dollar`，票種是 `Child Ticket`、`Student Ticket`、`Full Ticket`。

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Age: `），評分時提示文字會被忽略，只比對其餘輸出。
（第二個提示是 `Are you a student? `）

## 範例

輸入（每行一筆）：

```
10
true
```

輸出：

```
Child Ticket: 50 dollar
```

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
