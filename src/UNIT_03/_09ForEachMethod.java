package UNIT_03;

import java.util.*;

public class _09ForEachMethod {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Sahil");
        names.add("Abdul");
        names.add("Rahul");

        // 1 for each
        System.out.println("Using Lambda:");

        names.forEach(name -> System.out.println(name));

        // 1. Using Lambda Expression
        List<Integer> number = Arrays.asList(10, 20, 30, 40);

        number.forEach(num -> {
            System.out.println(num * 2);
        });


        // 2. Using Method Reference
        System.out.println("\nUsing Method Reference:");

        names.forEach(System.out::println);


        // 3. Using Stream API
        System.out.println("\nUsing Stream API:");

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        numbers.stream()
                .filter(num -> num > 20)
                .forEach(num -> System.out.println(num));
    }
}
