package UNIT_03;

// Sealed Parent Class

sealed class Vehicle4 permits Car3, Bike, Truck {

    void display() {
        System.out.println("This is a Vehicle");
    }
}


// 1. Final Subclass

final class Car3 extends Vehicle4 {

    void carDetails() {
        System.out.println("Car is running");
    }
}


// 2. Sealed Subclass

sealed class Bike extends Vehicle4 permits SportsBike {

    void bikeDetails() {
        System.out.println("Bike is running");
    }
}


// Child of Sealed Bike

final class SportsBike extends Bike {

    void sportsBikeDetails() {
        System.out.println("Sports Bike is running");
    }
}


// 3. Non-sealed Subclass

non-sealed class Truck extends Vehicle4 {

    void truckDetails() {
        System.out.println("Truck is running");
    }
}


// Truck can be extended because it is non-sealed

class HeavyTruck extends Truck {

}


public class _16SealedClassDemo {

    public static void main(String[] args) {

        // Car Object
        Car3 c = new Car3();
        c.display();
        c.carDetails();


        // Bike Object
        SportsBike b = new SportsBike();
        b.display();
        b.bikeDetails();
        b.sportsBikeDetails();


        // Truck Object
        HeavyTruck t = new HeavyTruck();
        t.display();
        t.truckDetails();
    }
}
