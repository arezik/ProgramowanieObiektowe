package zad02.sub;

import zad02.base.Person;

public class OtherClass {
    public void testAccess() {
        Person p = new Person();
        System.out.println(p.publicField);
    }
}
