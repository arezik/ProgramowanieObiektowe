package zad05;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Hau!");
    }

    public void digHole() {
        System.out.println("Pies kopie dziure.");
    }
}
