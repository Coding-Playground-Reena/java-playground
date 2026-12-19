# 班級通訊錄

## Student

- 欄位：`id`、`name`、`phone`（都是 `String`）
- `Student(String id, String name, String phone)`

## ClassDirectory

- `ClassDirectory(String className)`
- `void addStudent(String id, String name, String phone)`：新增一位學生（`id` 已經存在就**不新增**）
- `Student findById(String id)`：找不到回傳 `null`
- `int count()`：目前學生人數
- `String listAll()`：回傳多行字串，**依學號由小到大排序**（字串比較），每行 `<id> <name> <phone>`，行與行用 `\n` 連接，最後沒有多餘的換行。沒有學生時回傳空字串。

## 範例

加入 `1101 Alice`、`1103 Bob`、`1102 Carol` 之後，`listAll()` 的順序是 1101、1102、1103。

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
