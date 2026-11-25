package zad3;

public class Main {
    public static void main(String[] args) {
        Company firma = new Company("Ryżpol");
        Company.Department Dzial = firma.new Department("Sortownia ryzu biał-brąz");
        Dzial.printNames();
    }
}
