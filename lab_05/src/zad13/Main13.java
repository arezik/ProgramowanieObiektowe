package zad13;

public class Main13 {
    public static void printShape(Shape shape) {
        System.out.println(shape.getName() + ": " + shape.area());
    }

    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 5),
            new Triangle(6, 2)
        };

        for (Shape shape : shapes) {
            printShape(shape);
        }
    }
}
