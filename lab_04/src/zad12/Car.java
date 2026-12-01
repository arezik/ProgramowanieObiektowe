package zad12;

public class Car extends Vehicle {
    private int doors;

    public Car(String brand, int year, int doors) {
        super(brand, year);
        this.doors = doors;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Drzwi: " + doors);
    }

    @Override
    public String toString() {
        return "Car{brand='" + getBrand() + "', year=" + year + ", doors=" + doors + "}";
    }
}
