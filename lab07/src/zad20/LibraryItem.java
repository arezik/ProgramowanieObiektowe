package zad20;

public abstract class LibraryItem {
    private int id;
    private String title;
    private static int numberOfItems = 0;

    protected LibraryItem(int id, String title) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID musi byc wieksze od 0");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Tytul nie moze byc pusty");
        }
        this.id = id;
        this.title = title;
        numberOfItems++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public static int getNumberOfItems() {
        return numberOfItems;
    }

    public abstract int getLoanDays();

    public String getInformation() {
        return title + " " + getLoanDays() + " dni";
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + getInformation();
    }
}
