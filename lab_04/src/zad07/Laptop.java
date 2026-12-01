package zad07;

public class Laptop extends Computer {
    private int batteryCapacityWh;

    public Laptop(String manufacturer, int ramGb, int batteryCapacityWh) {
        super(manufacturer, ramGb);
        this.batteryCapacityWh = batteryCapacityWh;
    }

    public void showBattery() {
        System.out.println("Bateria: " + batteryCapacityWh + " Wh");
    }
}
