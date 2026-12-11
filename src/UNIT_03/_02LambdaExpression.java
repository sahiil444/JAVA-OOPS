package UNIT_03;

@FunctionalInterface
interface Calculator2 {
    int calculate(int a, int b);
}

@FunctionalInterface
interface Message {
    void show();
}

@FunctionalInterface
interface Square {
    int calculate(int n);
}

public class _02LambdaExpression {


    public static void main(String[] args) {

        // Zero Parameter Lambda
        Message m = () -> System.out.println("Hello Java");
        m.show();


        // Single Parameter Lambda
        Square s = n -> n * n;
        System.out.println("Square: " + s.calculate(5));


        // Multiple Parameter Lambda
        Calculator2 c = (a, b) -> a + b;

        System.out.println("Addition: " + c.calculate(10, 20));


        // Multiple Statements in Lambda
        Calculator2 c2 = (a, b) -> {
            int sum = a + b;
            return sum;
        };

        System.out.println("Sum: " + c2.calculate(15, 25));
    }
}