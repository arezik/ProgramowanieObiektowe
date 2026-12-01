package zad09;

public class Sparrow extends Bird implements Flyable {
    @Override
    public void eat() {
        System.out.println("Wrobel je.");
    }

    @Override
    public void fly() {
        System.out.println("Wrobel leci.");
    }
}
