import java.util.List;

abstract class Shape {
    // TODO: 欄位

    Shape(String name) {
        // TODO
    }

    String getName() {
        return "";
    }

    abstract double area();

    String describe() {
        return "";
    }
}

class Circle extends Shape {
    Circle(double radius) {
        super("Circle");
        // TODO
    }

    double area() {
        return 0;
    }
}

class Rectangle extends Shape {
    Rectangle(double width, double height) {
        super("Rectangle");
        // TODO
    }

    double area() {
        return 0;
    }
}

class Triangle extends Shape {
    Triangle(double base, double height) {
        super("Triangle");
        // TODO
    }

    double area() {
        return 0;
    }
}

class ShapeUtil {
    static double totalArea(List<Shape> shapes) {
        return 0;
    }

    static Shape largest(List<Shape> shapes) {
        return null;
    }
}
