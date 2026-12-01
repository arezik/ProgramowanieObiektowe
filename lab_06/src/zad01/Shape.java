package zad01;

public abstract class Shape {
    public abstract double area();

    public void printInformation() {
        System.out.println("Area: " + area());
    }
}
