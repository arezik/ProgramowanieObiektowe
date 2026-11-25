package zad3;

public class Company {
    String name;

    public Company(String name) {
        this.name = name;
    }

    public class Department{
        String name;

        public Department(String name) {
            this.name = name;
        }
        public void printNames(){
            System.out.println(this.name + " " + Company.this.name);
        }
    }
}
