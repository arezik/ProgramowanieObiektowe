package zad10;

public class Main10 {
    public static void main(String[] args) {
        Report report = new Report();
        Report copy = report.copy();
        System.out.println(copy.getClass().getSimpleName());
    }
}
