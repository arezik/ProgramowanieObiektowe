package zad01;

public class Main1 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 5),
            new Triangle(6, 2)
        };

        for (Shape shape : shapes) {
            shape.printInformation();
        }
    }
}
