package zad07;

public class Computer extends Device {
    private int ramGb;

    public Computer(String manufacturer, int ramGb) {
        super(manufacturer);
        this.ramGb = ramGb;
    }

    public void showRam() {
        System.out.println("RAM: " + ramGb + " GB");
    }
}
