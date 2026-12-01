package zad5;

public class Main {
    public static void main(String[] args) {
        Car original = new Car("Toyota", "Yaris", 2000, 700000);
        Car copy = new Car(original);

        copy.drive(500);
        copy.brand = "Lexus";

        original.showInformation();

        copy.showInformation();
    }
}