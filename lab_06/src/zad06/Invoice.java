package zad06;

public class Invoice implements Printable {
    @Override
    public void printHeader() {
        System.out.println("=== INVOICE ===");
    }

    @Override
    public void print() {
        System.out.println("Tresc faktury.");
    }
}
