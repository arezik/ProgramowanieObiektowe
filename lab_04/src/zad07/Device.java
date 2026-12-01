package zad07;

public class Device {
    private String manufacturer;

    public Device(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void turnOn() {
        System.out.println("Urzadzenie " + manufacturer + " wlaczone");
    }
}
