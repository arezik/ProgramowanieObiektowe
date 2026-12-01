package zad12;

public class Main12 {
    public static void main(String[] args) {
        Car car = new Car("Audi", 2022, 4);
        Motorcycle moto = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5);

        car.info();
        System.out.println(car);
        moto.info();
        truck.info();
    }
}
