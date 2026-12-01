package zad12;

public class Truck extends Vehicle {
    private double maxLoad;

    public Truck(String brand, int year, double maxLoad) {
        super(brand, year);
        this.maxLoad = maxLoad;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Ladownosc: " + maxLoad + " t");
    }
}
