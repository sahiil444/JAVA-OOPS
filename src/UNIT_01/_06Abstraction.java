package UNIT_01;

abstract class Animal3 {

    Animal3(){
        System.out.println("i am a constructor of Animal class");
    }

    abstract void sound();

    void eat() {
        System.out.println("Animal is eating");
    }

}

class Dog3 extends Animal3 {

    Dog3(){
        System.out.println("i am a constructor of Dog class");
    }
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
    void describe(){
        System.out.println("i am a child class of Animal class");
    }
}

public class _06Abstraction {

    public static void main(String[] args) {

        Dog3 d = new Dog3();

        d.sound();
        d.eat();
        d.describe();
    }
}