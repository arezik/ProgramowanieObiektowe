package zad03;

public class Main3 {
    public static void present(Animal animal) {
        System.out.println(animal);
        animal.makeSound();
    }

    public static void main(String[] args) {
        present(new Dog());
        present(new Cat());
        present(new Cow());
    }
}
