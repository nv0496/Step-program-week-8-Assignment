// Abstract class Vehicle
abstract class Vehicle {
    // Abstract method
    abstract void start();

    // Concrete method
    void stop() {
        System.out.println("Vehicle has stopped.");
    }
}

// Interface Fuel
interface Fuel {
    void refuel();
}

// Class Car extends Vehicle and implements Fuel
class Car extends Vehicle implements Fuel {
    private String name;

    Car(String name) {
        this.name = name;
    }

    // Implement abstract method start()
    @Override
    void start() {
        System.out.println(name + " car started.");
    }

    // Implement interface method refuel()
    @Override
    public void refuel() {
        System.out.println(name + " car refueled.");
    }
}

// Test class
public class TestVehicle {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota");

        myCar.start();   // Calls abstract method implementation
        myCar.stop();    // Calls concrete method from abstract class
        myCar.refuel();  // Calls interface method implementation
    }
}
