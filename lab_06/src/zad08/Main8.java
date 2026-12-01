package zad08;

public class Main8 {
    public static void main(String[] args) {
        TextDocument doc = new TextDocument();
        doc.write("Przykladowy tekst");
        System.out.println(doc.read());
    }
}
