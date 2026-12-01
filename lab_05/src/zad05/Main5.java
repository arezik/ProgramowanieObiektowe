package zad05;

public class Main5 {
    public static void main(String[] args) {
        Dog dog = new Dog("Burek");
        Animal animal = dog;

        dog.makeSound();
        dog.digHole();

        animal.makeSound();

        dog.setName("Reksio");
        System.out.println(animal.getName());
    }
}
