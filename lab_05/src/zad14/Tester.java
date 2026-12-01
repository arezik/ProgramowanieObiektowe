package zad14;

public class Tester extends Employee {
    private double salary;

    public Tester(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}
