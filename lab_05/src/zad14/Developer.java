package zad14;

public class Developer extends Employee {
    private double salary;

    public Developer(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}
