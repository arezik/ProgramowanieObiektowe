package zad14;

public class Main14 {
    public static void main(String[] args) {
        Employee[] employees = {
            new Developer(9000),
            new Manager(12000),
            new Tester(7000)
        };

        for (Employee employee : employees) {
            System.out.println(employee.calculateSalary());
        }
    }
}
