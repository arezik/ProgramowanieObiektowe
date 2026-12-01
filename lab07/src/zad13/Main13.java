package zad13;

public class Main13 {
    public static void main(String[] args) {
        Account acc = new Account("Anna", 500);
        acc.deposit(200);
        System.out.println(acc.getOwner() + ": " + acc.getBalance());
    }
}
