package zad05;

public class Main5 {
    public static void main(String[] args) {
        Report report = new Report();

        Printable printable = report;
        printable.print();

        Exportable exportable = report;
        exportable.export();

        Savable savable = report;
        savable.save();
    }
}
