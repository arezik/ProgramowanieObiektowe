package zad02;

public abstract class Shape {
    private String name;

    protected Shape(String name) {
        System.out.println("Konstruktor Shape");
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    public void printInformation() {
        System.out.printf("%s: %.2f%n", name, area());
    }
}
