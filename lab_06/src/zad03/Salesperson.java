package zad03;

public class Salesperson extends Employee {
    private double sales;
    private double commissionRate;

    public Salesperson(String name, double baseSalary, double sales, double commissionRate) {
        super(name, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + sales * commissionRate;
    }
}
