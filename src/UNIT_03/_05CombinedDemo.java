package UNIT_03;

import java.util.function.*;

@FunctionalInterface
interface Operation {
    int calculate(int a, int b);
}

public class _05CombinedDemo {

    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        // Using Lambda Expression
        Operation multiplication = (a, b) -> a * b;

        System.out.println("Multiplication: " +
                multiplication.calculate(5, 4));


        // Using Method Reference
        Operation addition = _05CombinedDemo::add;

        System.out.println("Addition: " +
                addition.calculate(10, 20));


        // Using Built-in Functional Interface
        Predicate<Integer> check = n -> n > 10;

        System.out.println("Greater than 10: " +
                check.test(15));
    }
}
