public class Main6 {
    public static void main(String[] args) {
        Person first1 = new Person("Anna");
        Person second1 = first1;
        second1.name = "Maria";


        first1.introduceYourself();
        second1.introduceYourself();

        Person first2 = new Person("Anna");
        Person second2 = new Person(first2);
        second2.name = "Maria";


        first2.introduceYourself();
        second2.introduceYourself();
    }
}