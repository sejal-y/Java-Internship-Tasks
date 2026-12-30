
abstract class Vehicle {

    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    abstract void start();

    void display() {
        System.out.println("Brand: " + brand);
    }
}

interface Electric {
    void charge();
}

class Car extends Vehicle {

    Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println("Car starts with a key.");
    }
}

class Bike extends Vehicle {

    Bike(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println("Bike starts with a button.");
    }
}

class ElectricCar extends Vehicle implements Electric {

    ElectricCar(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println("Electric car starts silently.");
    }

    @Override
    public void charge() {
        System.out.println("Electric car is charging.");
    }
}

public class VehicleDemo {

    public static void main(String[] args) {

        Vehicle v1 = new Car("Toyota");
        Vehicle v2 = new Bike("Honda");
        Vehicle v3 = new ElectricCar("Tesla");

        v1.display();
        v1.start();

        v2.display();
        v2.start();

        v3.display();
        v3.start();

        ElectricCar e = new ElectricCar("Tesla");
        e.charge();
    }
}
