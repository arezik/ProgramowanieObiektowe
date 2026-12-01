package zad09;

public class Main9 {
    public static void main(String[] args) {
        Task task = new Task() {
            private int counter = 0;

            @Override
            public void execute() {
                counter++;
                System.out.println("Licznik: " + counter);
            }
        };

        for (int i = 0; i < 5; i++) {
            task.execute();
        }
    }
}
