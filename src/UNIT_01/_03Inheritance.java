package UNIT_01;


class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }

}

class Puppy extends Dog {

    void weep() {
        System.out.println("Weeping");
    }
}



class Cat extends Animal {

    void meow() {
        System.out.println("Meowing");
    }
}





public class _03Inheritance {

    public static void main(String[] args) {

        // Single Inheritance
        Dog d = new Dog();

        d.eat();
        d.bark();

       // Multilevel inheritance
        Puppy p = new Puppy();

        p.eat();
        p.bark();
        p.weep();
    }
}
