package zad11;

public class Car {
    private Engine engine;
    private Gearbox gearbox;

    public Car() {
        this.engine = new Engine();
        this.gearbox = new Gearbox();
    }

    public void start() {
        engine.start();
        gearbox.shiftGear(1);
        System.out.println("Samochod gotowy.");
    }
}
