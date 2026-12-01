public class Main8 {
    public static void main(String[] args) {
        Counter c1 = new Counter(5);
        Counter c2 = new Counter(10);

        c1.increaseOther(c2);

        System.out.println("c1: " + c1.value); // 5
        System.out.println("c2: " + c2.value); // 11
    }
}