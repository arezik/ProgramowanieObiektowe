package zad12;

public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Wozek boczny: " + hasSidecar);
    }
}
