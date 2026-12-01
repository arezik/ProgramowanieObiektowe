package zad03;

public class Developer extends Employee {
    private double overtimePay;

    public Developer(String name, double baseSalary, double overtimePay) {
        super(name, baseSalary);
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + overtimePay;
    }
}
