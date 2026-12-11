package UNIT_03;
import java.util.*;


interface MyInterface3 {
    void display();
}

class Main4 {

    public static void main(String[] args) {

        MyInterface3 obj = new MyInterface3() {

            @Override
            public void display() {
                System.out.println("Hello Java");
            }
        };

        obj.display();
    }
}

//Java 9 mein Anonymous Inner Class ke saath Diamond Operator use karna allowed kar diya gaya.

class Main5 {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>() {

            {
                add("Abdul");
                add("Sahil");

            }
        };

        System.out.println(list);
    }
}


//-------------------------------------Complete-Runnable-Code----------------------------------------------------------


class _11DiamondAnonymousDemo {

    public static void main(String[] args) {

        // Diamond Syntax with Anonymous Inner Class

        ArrayList<String> names = new ArrayList<>() {

            @Override
            public boolean add(String name) {

                System.out.println("Adding: " + name);

                return super.add(name);
            }
        };

        names.add("Sahil");
        names.add("Ashu");
        names.add("Vikki");

        System.out.println("\nStudent Names:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}