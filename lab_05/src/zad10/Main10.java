package zad10;

public class Main10 {
    static void identify(Animal animal) {
        System.out.println("Animal");
    }

    static void identify(Dog dog) {
        System.out.println("Dog");
    }

    public static void main(String[] args) {
        Animal animal = new Dog();
        identify(animal);
        animal.makeSound();
    }
}
