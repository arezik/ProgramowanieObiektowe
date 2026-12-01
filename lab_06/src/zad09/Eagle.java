package zad09;

public class Eagle extends Bird implements Flyable {
    @Override
    public void eat() {
        System.out.println("Orzel je.");
    }

    @Override
    public void fly() {
        System.out.println("Orzel leci.");
    }
}
