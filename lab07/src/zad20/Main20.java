package zad20;

public class Main20 {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book(1, "Wiedzmin", "Andrzej Sapkowski"),
            new Magazine(2, "National Geographic", 12),
            new BoardGame(3, "Catan", 3)
        };

        Library library = new Library(items);

        for (LibraryItem item : library.getItems()) {
            System.out.println(item);
            library.printLoanInformation(item);
        }

        System.out.println("Liczba elementow: " + LibraryItem.getNumberOfItems());

        Reservable customReservation = new Reservable() {
            private boolean reserved = false;

            @Override
            public void reserve() {
                this.reserved = true;
            }

            @Override
            public boolean isReserved() {
                return this.reserved;
            }
        };

        System.out.println("Przed rezerwacja: " + customReservation.isReserved());
        customReservation.reserve();
        System.out.println("Po rezerwacji: " + customReservation.isReserved());
    }
}
