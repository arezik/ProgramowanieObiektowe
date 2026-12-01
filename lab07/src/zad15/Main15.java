package zad15;

public class Main15 {
    public static double calculate(Employee employee) {
        return employee.calculateSalary();
    }

    public static void main(String[] args) {
        System.out.println(calculate(new Developer(8000)));
        System.out.println(calculate(new Manager(10000, 2500)));
    }
}
