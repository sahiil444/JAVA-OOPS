package UNIT_01;

abstract class Animal5 {

    // Instance variable
    String name;

    // Static variable
    static int count = 0;

    // Final variable (constant)
    final String type = "Domestic Animal";

    // Constructor
    Animal5(String name) {
        this.name = name;
        count++;
        System.out.println("Animal Constructor");
    }

    // Abstract method
    abstract void sound();

    // Normal method
    void eat() {
        System.out.println(name + " is Eating");
    }

    // Static method
    static void showCount() {
        System.out.println("Total Animals: " + count);
    }
}

// Interface
interface Pet {

    // Constant (public static final by default)
    int MAX_AGE = 20;

    // Abstract method (public abstract by default)
    void play();

    // Default method
    default void sleep() {
        System.out.println("Pet is Sleeping");
    }

    // Static method
    static void info() {
        System.out.println("Pets are friendly");
    }
}

// Child class
class Dog5 extends Animal5 implements Pet {

    Dog5(String name) {
        super(name);
        System.out.println("Dog Constructor");
    }

    @Override
    void sound() {
        System.out.println(name + " is Barking");
    }

    @Override
    public void play() {
        System.out.println(name + " is Playing");
    }
}

public class _09InterfaceAbstraction {

    public static void main(String[] args) {

        Dog5 d = new Dog5("Tommy");

        d.sound();
        d.eat();
        d.play();
        d.sleep();

        System.out.println("Type: " + d.type);
        System.out.println("Max Age: " + Pet.MAX_AGE);

        Animal5.showCount();
        Pet.info();
    }
}