package zad1;

public class Computer {
    String model;

    public Computer(String model) {
        this.model = model;
    }
    public static class Specifications{
        int ramGb;
        int diskGb;
        String processor;

        public Specifications(int ramGb, int diskGb, String processor) {
            this.ramGb = ramGb;
            this.diskGb = diskGb;
            this.processor = processor;
        }
        public void print(){
            System.out.println(ramGb +" "+ diskGb +" "+ processor);
        }
    }
}
