package zad07;

public class Main7 {
    public static void main(String[] args) {
        Validator emailValidator = new Validator() {
            @Override
            public boolean isValid(String value) {
                if (value == null) {
                    return false;
                }
                int atIndex = value.indexOf('@');
                return atIndex > 0 && value.indexOf('.', atIndex) > atIndex + 1;
            }
        };

        System.out.println(emailValidator.isValid("jan@domena.pl"));
        System.out.println(emailValidator.isValid("jan@domena"));
    }
}
