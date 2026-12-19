# 溫度轉換器

建立 `TemperatureConverter`，記住一個溫度，並轉換成另一種單位。

## 需求

- `void setTemperature(double value, String unit)`：`unit` 是 `"C"`（攝氏）或 `"F"`（華氏）
- `double toCelsius()`：回傳攝氏溫度（本來就是攝氏就直接回傳）
- `double toFahrenheit()`：回傳華氏溫度
- `String convertAndShow()`：回傳字串，格式為 `30.0°C = 86.0°F`（兩個數字都四捨五入到小數 1 位，用 `String.format("%.1f", ...)`）。
  不管設定的是攝氏或華氏，一律是「`<攝氏>°C = <華氏>°F`」。

公式：`F = C × 9/5 + 32`，`C = (F − 32) × 5/9`

## 範例

```java
TemperatureConverter t = new TemperatureConverter();
t.setTemperature(98, "F");
t.convertAndShow();   // "36.7°C = 98.0°F"
```

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`（檔名是 Solution.java）。起始檔已經先放好空殼讓它能編譯，你要把 TODO 補完。
