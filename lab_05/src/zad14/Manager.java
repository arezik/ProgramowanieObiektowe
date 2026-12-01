package zad14;

public class Manager extends Employee {
    private double salary;

    public Manager(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}
