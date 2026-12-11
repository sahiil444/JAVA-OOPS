package UNIT_03;

import java.util.function.*;

//---------------------------------------(1) Static-Method-Reference----------------------------------------------------
interface Demo {
    void show();
}

class Test {

    static void display() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {

        Demo d = Test::display;

        d.show();
    }
}

//---------------------------------------(2) Instance-Method-Referenced-------------------------------------------------

interface Demo2 {
    void show();
}

class Test2 {

    void display() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {

        Test2 t = new Test2();

        Demo2 d = t::display;

        d.show();
    }
}
//---------------------------------------(3) Constructor-Method-Referenced----------------------------------------------

interface Message2 {
    Student2 get(String name);
}

class Student2 {

    Student2(String name) {
        System.out.println(name);
    }
}

class Test3 {

    public static void main(String[] args) {

        Message2 m = Student2::new;

        m.get("Sahil");
    }
}



//-----------------------------------------------Combined-Code----------------------------------------------------------

@FunctionalInterface
interface MyInterface {
    void display();
}

@FunctionalInterface
interface StudentCreator {
    Student create(String name);
}

@FunctionalInterface
interface StringConverter {
    String convert(String str);
}


class Student {

    String name;

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Student: " + name);
    }

    static void message() {
        System.out.println("Hello from Static Method");
    }
}


public class _04MethodReferences {

    public static void main(String[] args) {

        // 1. Static Method Reference
        MyInterface r = Student::message;

        r.display();


        // 2. Instance Method Reference
        Student s = new Student("Sahil");

        MyInterface r2 = s::display;

        r2.display();


        // 3. Constructor Reference
        StudentCreator f = Student::new;

        Student s2 = f.create("Abdul");

        s2.display();


        // 4. Arbitrary Object Method Reference
        StringConverter convert = String::toUpperCase;

        System.out.println(convert.convert("java"));
    }
}