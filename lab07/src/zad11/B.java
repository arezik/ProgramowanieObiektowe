package zad11;

public class B extends A {
    public B() {
        System.out.println("B()");
    }

    @Override
    public void show() {
        System.out.println("B.show");
    }
}
