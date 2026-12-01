package zad12;

public class Vehicle {
    private String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void info() {
        System.out.println(brand + " (" + year + ")");
    }
}
