package zad06;

public class Main6 {
    public static void main(String[] args) {
        Printable report = new Report();
        report.printHeader();
        report.print();

        Printable invoice = new Invoice();
        invoice.printHeader();
        invoice.print();
    }
}
