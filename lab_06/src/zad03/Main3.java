package zad03;

public class Main3 {
    public static void main(String[] args) {
        Employee[] employees = {
            new Developer("Anna", 9000, 1200),
            new Manager("Jan", 11000, 2500),
            new Salesperson("Ewa", 6000, 30000, 0.1)
        };

        for (Employee employee : employees) {
            employee.printPayslip();
        }
    }
}
