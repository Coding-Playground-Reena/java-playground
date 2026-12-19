# 密碼檢查工具

`PasswordChecker` 是一個工具類別，只有 `static` 方法（不需要建立物件）。

## 需求

- `static boolean isLongEnough(String password)`：長度 ≥ 8
- `static boolean hasDigit(String password)`：至少有一個數字
- `static boolean hasUpper(String password)`：至少有一個大寫英文字母
- `static boolean isStrong(String password)`：以上三項都符合

## 範例

```java
PasswordChecker.isStrong("Passw0rdX");  // true
PasswordChecker.isStrong("password");   // false
```

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
