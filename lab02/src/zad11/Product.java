public class Product {
    String name;
    double price;

    // Usunięto 'void' - teraz jest to poprawny konstruktor
    public Product(String name, double price) {
        // Użyto 'this', aby przypisać parametry do pól obiektu
        this.name = name;
        this.price = price;
    }

    public void show() {
        System.out.println(name + ": " + price);
    }
}