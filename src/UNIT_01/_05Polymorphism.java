package UNIT_01;

//-----------------------------------Compile-Time Polymorphism----------------------------------------------------------

class Addition2 {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void add(double a, double b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {

        Addition2 obj = new Addition2();

        obj.add(10, 20);
        obj.add(10, 20, 30);
        obj.add(10.5, 20.5);
    }
}

//------------------------------------------RUNTIME-POLYMORPHISM--------------------------------------------------------
//------------------------------------------PART-02(method overloading)-------------------------------------------------


class Vehicle2 {

    void run() {
        System.out.println("Vehicle is running");
    }
}

class Bike2 extends Vehicle2 {

    @Override
    void run() {
        System.out.println("Bike is running");
    }
}

//---------------------------------PART-02(Polymorphism overriding)----------------------------------------------------------


class Student5 {
    int x = 10;

    void study() {
        System.out.println("Student is studying");
    }
}

class Undergraduate extends Student5 {
    int x = 20;

    @Override
    void study() {
        System.out.println("Undergraduate is studying with notes");
    }
}

class Postgraduate extends Student5 {
    int x = 30;

    @Override
    void study() {
        System.out.println("Postgraduate is studying with research");
    }
}

public class _05Polymorphism{

//---------------------------------PART-02(method overloading)----------------------------------------------------------

/*    public static void main(String[] args) {

        Vehicle2 v = new Bike2(); //  Reference type = Vehicle ,Actual object  = Bike  and JVM actual object dekhti hai so Bike.run() execute hoga
        v.run();
    }
*/

//---------------------------------PART-02(Polymorphism overriding)----------------------------------------------------------

    public static void main(String[] args) {

        Student5 s1 = new Undergraduate();
        Student5 s2 = new Postgraduate();

        s1.study();
        s2.study();
        System.out.println(s1.x);
        System.out.println(s2.x);
    }


}
