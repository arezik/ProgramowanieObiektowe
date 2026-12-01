package zad08;

public class Main8 {
    public static void makeSound(Animal animal) {
        animal.makeSound();
    }

    public static void main(String[] args) {
        makeSound(new Dog());
        makeSound(new Cat());
        makeSound(new Cow());
    }
}
