package zad10;

public class Main10 {
    public static void main(String[] args) {
        Validator first = new NotBlankValidator();
        Validator second = new NotBlankValidator();

        System.out.println(first.isValid("Tekst"));
        System.out.println(second.isValid("   "));
    }
}
