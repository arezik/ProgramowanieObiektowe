package zad02;

import zad02.sub.Employee;
import zad02.sub.OtherClass;

public class Main2 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.testAccess();

        OtherClass other = new OtherClass();
        other.testAccess();
    }
}
