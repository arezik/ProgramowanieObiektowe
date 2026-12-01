package zad13;

public class Main13 {
    public static void main(String[] args) {
        ReportService service = new ReportService(new Database());
        service.generateReport();
    }
}
