package zad02;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Kolo");
        System.out.println("Konstruktor Circle");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
