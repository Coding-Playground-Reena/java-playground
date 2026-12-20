# 作業登記系統

> 對應課程：Java 程式設計 · Practice 65　｜　`p-jpr-homework-records`

老師用選單登記學生作業完成情況，用 `HashMap<String, Boolean>`（姓名 → 是否完成）。選單選項：

1. **新增**：輸入姓名、是否完成（`y`/`n`），`y` 是 `true`，其他是 `false`；姓名已存在就覆蓋
2. **修改狀態**：輸入姓名；不存在印 `Student not found.`，存在再輸入 `y/n`
3. **刪除**：輸入姓名；不存在印 `Student not found.`
4. **顯示全部**：直接印出整個 map，例如 `{Amy=false}`
5. **離開**：印 `System terminate.`，結束程式

其他選項印 `Invalid choice.`，然後回到選單。選單文字、`=> ` 與各個提示文字（`Please enter student name: `、`Has the homework been completed? (y/n): `、`Please enter the student name to modify: `、`Please enter the student name to delete: `）評分時會被忽略。

## 範例

輸入（每行一筆）：

```
1
Amy
y
2
Amy
n
4
5
```

輸出：

```
{Amy=false}
System terminate.
```

> **提示文字**：輸入前的提示可以不印，或照範例的提示文字原樣印；改寫成別的文字會被當成輸出而不通過。空行不影響評分。
> **結果輸出**：結果那幾行的文字、標點、空格、大小寫要和範例一致。

公開測資過了不代表完成——送出 PR 後還會用**隱藏測資**再驗一次，想想有沒有沒考慮到的輸入。

> 只要編輯 `Solution.java`；類別要叫 `public class Solution`，程式從 `main` 開始。評分會把測資當成鍵盤輸入餵進去，再比對你印出的內容。
