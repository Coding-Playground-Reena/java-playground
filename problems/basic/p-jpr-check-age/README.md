# 會員年齡驗證（throws）

> 對應課程：Java 程式設計 · Practice 82　｜　`p-jpr-check-age`

寫方法 `checkAge(int age)`：年齡必須大於 0 且不超過 120，不合理時方法**本身不處理**，而是拋出 `IllegalArgumentException("Invalid age thrown")`，交給呼叫端 `catch`。

`main` 反覆讀入年齡直到沒有輸入：合法就印 `Age is valid: <年齡>`；不合法就把例外物件直接印出（`System.out.println(e)`）：`java.lang.IllegalArgumentException: Invalid age thrown`。提示文字：`Enter age: `（評分時會被忽略）。

## 範例

輸入（每行一筆）：

```
25
-5
150
```

輸出：

```
Age is valid: 25
java.lang.IllegalArgumentException: Invalid age thrown
java.lang.IllegalArgumentException: Invalid age thrown
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
