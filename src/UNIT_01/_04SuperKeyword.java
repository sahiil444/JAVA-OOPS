package UNIT_01;

//----------------------------------------------PART-01-----------------------------------------------------------------

class Animal2 {

    String name = "Animal";

    Animal2() {
        System.out.println("Animal constructor");
    }

    void show() {
        System.out.println("Animal method");
    }
}

class Dog2 extends Animal2 {

    String name = "Dog";

    Dog2() {
        super();
    }

    void display() {

        System.out.println(name);
        System.out.println(super.name);

        super.show();
    }
}

//----------------------------------------------PART-02-----------------------------------------------------------------

class Vehicle {

    protected String brand;
    protected int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}

class Car extends Vehicle {

    int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {

        super(brand, speed);

        this.numberOfDoors = numberOfDoors;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Doors: " + numberOfDoors);
    }
}


public class _04SuperKeyword {

    public static void main(String[] args) {

        Dog2 d = new Dog2();

        d.display();

        Car c = new Car("Toyota", 180, 4);

        c.display();
    }
}
