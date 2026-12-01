package zad04;

public class Administrator extends Employee {
    private double salary;

    public Administrator(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}
