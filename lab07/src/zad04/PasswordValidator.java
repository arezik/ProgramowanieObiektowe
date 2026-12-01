package zad04;

public class PasswordValidator {
    private class ValidationResult {
        private boolean valid;
        private String message;

        private ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }

    private ValidationResult check(String password) {
        if (password == null || password.length() < 8) {
            return new ValidationResult(false, "Haslo za krotkie");
        }
        return new ValidationResult(true, "Haslo poprawne");
    }

    public boolean isValid(String password) {
        return check(password).valid;
    }

    public String getValidationMessage(String password) {
        return check(password).message;
    }
}
