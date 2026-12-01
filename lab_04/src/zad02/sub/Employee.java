package zad02.sub;

import zad02.base.Person;

public class Employee extends Person {
    public void testAccess() {
        System.out.println(protectedField);
        System.out.println(publicField);
    }
}
