package zad06;

public class Main6 {
    public static void main(String[] args) {
        int minimumLength = 5;

        class Validator {
            public boolean isValid(String value) {
                return value != null && value.length() >= minimumLength;
            }
        }

        Validator validator = new Validator();
        System.out.println(validator.isValid("Java"));
        System.out.println(validator.isValid("Programowanie"));
    }
}
