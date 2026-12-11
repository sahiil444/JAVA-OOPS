package UNIT_03;

import java.util.ArrayList;

public class _12LocalVariableTypeInferenceDemo {

    public static void main(String[] args) {

        // String type inferred
        var name = "Sahil";

        // int type inferred
        var age = 20;

        // double type inferred
        var marks = 85.5;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);

        // ArrayList type inferred
        var names = new ArrayList<String>();

        names.add("Abdul");
        names.add("Sahil");
        names.add("Rahul");

        System.out.println("\nNames:");

        // Enhanced for loop with var
        for (var student : names) {
            System.out.println(student);
        }

        // For loop with var
        System.out.println("\nNumbers:");

        for (var i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}
