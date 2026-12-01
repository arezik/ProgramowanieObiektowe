package zad12;

public class Main12 {
    public static void main(String[] args) {
        new OrderService(new CardPayment()).checkout(100.0);
        new OrderService(new BlikPayment()).checkout(50.0);
        new OrderService(new TransferPayment()).checkout(200.0);
    }
}
