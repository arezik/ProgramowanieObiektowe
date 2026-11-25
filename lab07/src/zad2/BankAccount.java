package zad2;

public class BankAccount {
    String owner;
    double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
    public class Transaction{
        String description;
        double amount;

        public Transaction(String description, double amount) {
            this.description = description;
            this.amount = amount;
        }
        public void print(){
            System.out.println(owner +" "+ balance +" Transakcja: " +description+" O wartości: "+amount);
        }
    }

}
