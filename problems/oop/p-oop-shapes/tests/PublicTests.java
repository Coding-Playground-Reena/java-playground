public class PublicTests {
    public static void run(Check c) {
        c.test("各圖形面積", () -> {
            Check.near(Math.PI * 4, new Circle(2).area());
            Check.near(12.0, new Rectangle(3, 4).area());
            Check.near(6.0, new Triangle(3, 4).area());
        });
        c.test("describe 用到子類別的面積", () -> {
            Check.eq("Circle area=12.57", new Circle(2).describe());
            Check.eq("Rectangle area=12.00", new Rectangle(3, 4).describe());
        });
        c.test("總面積", () -> Check.near(18.0, ShapeUtil.totalArea(java.util.List.of(new Rectangle(3, 4), new Triangle(3, 4)))));
    }
}
