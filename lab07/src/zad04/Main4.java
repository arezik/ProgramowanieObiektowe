package zad04;

public class Main4 {
    public static void main(String[] args) {
        PasswordValidator validator = new PasswordValidator();
        System.out.println(validator.isValid("abc"));
        System.out.println(validator.getValidationMessage("abc"));
        System.out.println(validator.getValidationMessage("tajneHaslo123"));
    }
}
