package UNIT_03;

//-------------------------------------------Static Method-------------------------------------------------------------

interface MyInterface2 {

    static void display() {
        System.out.println("Static Method in Interface");
    }
}

class StaticMethodDemo {

    public static void main(String[] args) {

        MyInterface2.display();
    }
}

//--------------------------Can We Call Static Methods Using Implementation Class -> NO--------------------------------

interface Animal {

    static void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog implements Animal {
}

class StaticMethodDemo2 {

    public static void main(String[] args) {

        Animal.sound();

//         Dog.sound();  // Compilation Error
    }
}

//--------------------------------------Can We Override Static Methods -> No--------------------------------------------

interface Vehicle2 {

    static void start() {
        System.out.println("Vehicle Started");
    }
}

class Car2 implements Vehicle2 {

    static void start() {
        System.out.println("Car Started");
    }
}

class StaticMethodDemo3 {

    public static void main(String[] args) {

        Vehicle2.start();

        Car2.start();
    }
}

//----------------------------------------------Multiple Static Methods in Interface-----------------------------------

interface Calculator3 {

    static int add(int a, int b) {
        return a + b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    static void display() {
        System.out.println("Calculator Interface");
    }
}

class StaticMethodDemo4 {

    public static void main(String[] args) {

        System.out.println(Calculator3.add(10, 20));

        System.out.println(Calculator3.multiply(5, 4));

        Calculator3.display();
    }
}

//-------------------------------------default+static method --------------------------------------------------------

interface Demo3 {

    default void show() {
        System.out.println("Default Method");
    }

    static void display() {
        System.out.println("Static Method");
    }
}

class Test4 implements Demo3 {
}

class Main3 {

    public static void main(String[] args) {

        Test4 t = new Test4();

        t.show();

        Demo3.display();
    }
}