package zad14;

public class ConsoleStorage implements Storage {
    @Override
    public void save(String data) {
        System.out.println("Zapis na konsole: " + data);
    }
}
