# 圖書館系統

設計三個類別：`Book`、`Member`、`Library`。

## Book

- 欄位（都要 `private`）：`id`、`title`、`author`；`static` 的 `catalogSize`（已建立幾本書）和用來產生編號的計數器
- 建構元：
  - `Book(String title, String author)`：`id` 自動遞增，**第一本是 1**
  - `Book(String title)`：作者是 `"Unknown"`（請用 `this(...)` 呼叫上一個）
  - `Book(String title, String author, int id)`：指定 `id`；**如果這個 id 已經被別的書用過**，改用自動遞增的 id
- 每建立一本書，`catalogSize` 加 1
- `static int getCatalogSize()`
- `String info()`：`Book[id=1, title=Clean Code, author=Robert C. Martin]`
- `int getId()`、`String getTitle()`
- `static void reset()`：把編號計數器、`catalogSize`、已使用的 id 全部歸零（**評分時每個測試開始前會呼叫它**）

## Member

- 欄位（`private`）：`name`、`borrowedCount`；`static` 的 `memberCount`
- `Member(String name)`；每建立一位會員 `memberCount` 加 1
- `void borrow(Book b)`：借書，`borrowedCount` 加 1
- `void borrow(int bookId)`：只用編號借書，`borrowedCount` 加 1
- `static int getMemberCount()`
- `String profile()`：`Member[name=Alice, borrowed=2]`
- `static void reset()`：`memberCount` 歸零

## Library

- `Library(String name)`
- `void addBook(Book b)`、`void register(Member m)`
- `Book find(String title)`、`Book find(int id)`：找不到回傳 `null`
- `boolean lend(Member m, int bookId)`：找得到書就讓會員借（呼叫 `m.borrow(book)`）並回傳 `true`；找不到就印 `Book with id=<id> not found.` 並回傳 `false`（**不可丟出例外**）
- `String stats()`：回傳 `Library Stats - books: X, members: Y`。
  X 與 Y 要用 `Book.getCatalogSize()`、`Member.getMemberCount()` 取得，**不可以**直接去數 Library 裡的清單。

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
