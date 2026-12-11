package UNIT_03;



import java.util.function.*;

public class _03_BuildInFunctionalInterface {

    public static void main(String[] args) {

        // 1. Predicate
        Predicate<Integer> isEven = n -> n % 2 == 0;

        System.out.println("Predicate: " + isEven.test(10));


        // 2. Function
        Function<Integer, Integer> square = n -> n * n;

        System.out.println("Function: " + square.apply(5));


        // 3. Consumer
        Consumer<String> display = name -> System.out.println("Consumer: " + name);

        display.accept("Sahil");


        // 4. Supplier
        Supplier<Double> randomValue = () -> Math.random();

        System.out.println("Supplier: " + randomValue.get());
    }
}
