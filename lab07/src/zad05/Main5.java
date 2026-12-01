package zad05;

public class Main5 {
    public static void validateNames(String[] names) {
        class NameValidator {
            public boolean isValid(String name) {
                return name != null && !name.isBlank() && name.length() >= 3;
            }
        }

        NameValidator validator = new NameValidator();
        for (String name : names) {
            if (validator.isValid(name)) {
                System.out.println("Poprawne: " + name);
            } else {
                System.out.println("Niepoprawne: " + name);
            }
        }
    }

    public static void main(String[] args) {
        String[] names = {"Jan", "Al", null, "   ", "Katarzyna"};
        validateNames(names);
    }
}
