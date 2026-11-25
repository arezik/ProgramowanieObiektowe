package zad2;

public class Main {
    public static void main(String[] args) {
        BankAccount Jurek = new BankAccount("Jurek", 1900.50);
        BankAccount Andrzej = new BankAccount("Andrzej", 12.90);
        BankAccount.Transaction transaction = Jurek.new Transaction("Withdraw", 10.2);
        BankAccount.Transaction transaction2 = Andrzej.new Transaction("Rent", 105.00);

        transaction.print();
        transaction2.print();
    }
}
