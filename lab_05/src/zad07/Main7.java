package zad07;

public class Main7 {
    public static void specialAction(Animal animal) {
        if (animal instanceof Dog dog) {
            dog.digHole();
        } else if (animal instanceof Cat cat) {
            cat.climb();
        } else {
            System.out.println("Brak specjalnej akcji.");
        }
    }

    public static void main(String[] args) {
        specialAction(new Dog());
        specialAction(new Cat());
        specialAction(new Animal());
    }
}
