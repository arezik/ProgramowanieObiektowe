package zad12;

public class CardPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Platnosc karta: " + amount);
    }
}
