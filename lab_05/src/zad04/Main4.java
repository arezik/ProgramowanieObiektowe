package zad04;

public class Main4 {
    public static void main(String[] args) {
        Employee[] employees = {
            new Developer("Anna", 9000),
            new Tester("Piotr", 50, 160),
            new Manager("Jan", 10000, 2500),
            new Administrator("Ewa", 7500)
        };

        for (Employee employee : employees) {
            System.out.println(employee.getName() + ": " + employee.calculateSalary());
        }
    }
}
