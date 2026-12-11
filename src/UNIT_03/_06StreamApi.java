package UNIT_03;

import java.util.*;
import java.util.stream.*;

public class _06StreamApi {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                10, 20, 10, 30, 40, 20, 50
        );

        // Filter
        System.out.println("Even Numbers:");

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);


        // Map
        System.out.println("Squares:");

        numbers.stream()
                .map(n -> n * n)
                .forEach(System.out::println);


        // Count
        long count = numbers.stream()
                .filter(n -> n > 20)
                .count();

        System.out.println("Count: " + count);


        // Distinct
        System.out.println("Distinct Elements:");

        numbers.stream()
                .distinct()
                .forEach(System.out::println);


        // All Match
        boolean result = numbers.stream()
                .allMatch(n -> n > 0);

        System.out.println("All Positive: " + result);


        // Iterate
        System.out.println("Iterate:");

        Stream.iterate(1, n -> n + 1)
                .limit(5)
                .forEach(System.out::println);


        // Collect
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Collected List: " + evenNumbers);
    }
}

// -----------------------------------Ex-Filtering Collection using Stream---------------------------------------------

class Product {

    int id;
    String name;
    float price;

    Product(int id, String name, float price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Main {

    public static void main(String[] args) {

        List<Product> productsList = new ArrayList<>();

        productsList.add(new Product(1, "HP Laptop", 25000f));
        productsList.add(new Product(2, "Dell Laptop", 30000f));
        productsList.add(new Product(3, "Lenovo Laptop", 28000f));
        productsList.add(new Product(4, "Sony Laptop", 28000f));
        productsList.add(new Product(5, "Apple Laptop", 90000f));


        // Filtering and collecting product prices

        List<Float> productPriceList = productsList.stream()
                .filter(p -> p.price > 30000)
                .map(p -> p.price)
                .collect(Collectors.toList());

        System.out.println(productPriceList);


        productsList.stream()
                .filter(product -> product.price <= 30000)
                .forEach(product -> System.out.println(product.name));


    }
}



