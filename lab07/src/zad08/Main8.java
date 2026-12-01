package zad08;

public class Main8 {
    public static void main(String[] args) {
        Button button = new Button();
        button.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("Przycisk klikniety.");
            }
        });
        button.click();
    }
}
