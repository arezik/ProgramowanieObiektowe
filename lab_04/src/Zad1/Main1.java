import Zad1.Employee;

public class Main1 {
    public static void main(String[] args) {
        Employee employee = new Employee("Jan", "Kowalski", "Programista");

        employee.displayData();

        System.out.println("getter " + employee.getFirstName());
        //System.out.println("Bezpośrednio " + employee.lastName);
    }
}