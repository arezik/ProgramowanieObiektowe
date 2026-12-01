package zad14;

public class Main14 {
    public static void main(String[] args) {
        new ReportService(new DatabaseStorage()).generateReport();
        new ReportService(new FileStorage()).generateReport();
        new ReportService(new ConsoleStorage()).generateReport();
    }
}
