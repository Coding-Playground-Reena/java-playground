# 全名處理

> 對應課程：Java 程式設計 · Practice 38　｜　`p-jpr-full-name`

讓使用者輸入自己的全名（格式：姓 + 一個空白 + 名，例如 `Chen Wei`），輸出：

```
Last name: <姓>
First name: <名>
Total characters (excluding space): <不含空白的字元數>
First character of first name: <名的第一個字元>
Uppercase full name: <全大寫>
Lowercase full name: <全小寫>
```

**提示文字**：輸入前要先印出題目範例裡的提示文字（例如 `Please enter your full name: `），評分時提示文字會被忽略，只比對其餘輸出。


## 範例

輸入（每行一筆）：

```
Chen Wei
```

輸出：

```
Last name: Chen
First name: Wei
Total characters (excluding space): 7
First character of first name: W
Uppercase full name: CHEN WEI
Lowercase full name: chen wei
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
