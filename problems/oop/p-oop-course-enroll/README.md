# 大學課程管理

## Course

- 欄位（`private`）：`courseName`、`teacherName`
- `Course(String courseName, String teacherName)`
- `String getCourseName()`
- **內部類別** `Schedule`（寫在 `Course` 裡面，不是 `static`）：
  - 欄位 `dayOfWeek`、`time`；建構元 `Schedule(String dayOfWeek, String time)`
  - `void printSchedule()`：印出 `Schedule: <課程名稱> on <星期> at <時間>`（課程名稱要從外層的 `Course` 取得）

建立內部類別物件的寫法：`Course.Schedule s = course.new Schedule("Tuesday", "10:00");`

## Student

- 欄位（`private`）：`name`、`studentId`
- `Student(String name, String studentId)`
- `void enroll(Course course)`：印出 `Student <name> enrolled in <課程名稱>.`
- `void printInfo()`：印出 `Student: <name> (ID: <studentId>)`

## 範例

```java
Course java = new Course("Java Programming", "Dr. Smith");
Student alice = new Student("Alice", "S12345");
alice.enroll(java);        // Student Alice enrolled in Java Programming.
java.new Schedule("Tuesday", "10:00").printSchedule();   // Schedule: Java Programming on Tuesday at 10:00
alice.printInfo();         // Student: Alice (ID: S12345)
```

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
