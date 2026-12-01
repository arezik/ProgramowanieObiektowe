package zad04;

public class Tester extends Employee {
    private double hourlyRate;
    private int hours;

    public Tester(String name, double hourlyRate, int hours) {
        super(name);
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hours;
    }
}
