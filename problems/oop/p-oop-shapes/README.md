# 圖形面積

## Shape（抽象類別）

- 欄位 `private String name`；建構元 `Shape(String name)`
- `String getName()`
- `abstract double area()`：子類別一定要實作
- `String describe()`：**不是**抽象的，回傳 `<name> area=<面積，小數 2 位>`，例如 `Circle area=12.57`（用 `String.format("%.2f", ...)`）。它要呼叫 `area()`，所以每個子類別自動有正確的說明文字。

## 子類別

- `Circle(double radius)`：名稱 `"Circle"`，面積 `π × r²`（用 `Math.PI`）
- `Rectangle(double width, double height)`：名稱 `"Rectangle"`
- `Triangle(double base, double height)`：名稱 `"Triangle"`，面積 `base × height / 2`

## ShapeUtil

- `static double totalArea(java.util.List<Shape> shapes)`：所有圖形面積加總
- `static Shape largest(java.util.List<Shape> shapes)`：面積最大的（有並列取先出現的）；空清單回傳 `null`

> 只要編輯 `Solution.java`，**不要**在類別前面加 `public`。起始檔已經放好空殼讓它能編譯，你要把 TODO 補完。
