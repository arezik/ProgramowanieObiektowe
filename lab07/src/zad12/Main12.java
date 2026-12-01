package zad12;

public class Main12 {
    public static void main(String[] args) {
        Employee manager = new Manager("Jan", 10000, 2000);
        System.out.println(manager.getName() + ": " + manager.calculateSalary());
    }
}
