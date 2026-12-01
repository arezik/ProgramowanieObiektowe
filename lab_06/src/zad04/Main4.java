package zad04;

public class Main4 {
    public static void main(String[] args) {
        Printable[] elements = {
            new Invoice(),
            new Report(),
            new Ticket()
        };

        for (Printable element : elements) {
            element.print();
        }
    }
}
