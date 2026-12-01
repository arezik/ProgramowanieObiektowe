package zad05;

public class Report implements Printable, Exportable, Savable {
    @Override
    public void print() {
        System.out.println("Drukowanie raportu.");
    }

    @Override
    public void export() {
        System.out.println("Eksport raportu.");
    }

    @Override
    public void save() {
        System.out.println("Zapis raportu.");
    }
}
