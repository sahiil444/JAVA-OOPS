package UNIT_03;

interface Sayable {

    // Default method
    default void say() {
        System.out.println("Hello, this is default method");
    }

    // Abstract method
    void sayMore(String msg);
}

class DefaultMethods implements Sayable {

    public void sayMore(String msg) {
        System.out.println(msg);
    }
}

public class _07DefaultMethod {


    public static void main(String[] args) {

        DefaultMethods dm = new DefaultMethods();

        dm.say();
        dm.sayMore("Work is worship");
    }
}

//------------------------------------------------Override-defaultMethod-----------------------------------------------

interface Vehicle {

    default void start() {
        System.out.println("Vehicle Started");
    }
}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car Started");
    }
}

class Main2 {

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
    }
}
