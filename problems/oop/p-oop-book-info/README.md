# 書籍資訊

建立一個 `Book` 類別，記錄書名、作者和出版年份。

## 需求

- 欄位：`String title`、`String author`、`int year`
- 建構元：`Book(String title, String author, int year)`，把參數存進欄位（注意 `this`）
- 方法：`String info()`，回傳 `書名 by 作者 (年份)`

## 範例

```java
Book b = new Book("Java Class", "Alice", 2021);
b.info();   // "Java Class by Alice (2021)"
```

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`（檔名是 Solution.java）。起始檔已經先放好空殼讓它能編譯，你要把 TODO 補完。
