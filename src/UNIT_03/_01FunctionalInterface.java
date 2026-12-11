package UNIT_03;

@FunctionalInterface
interface Calculator {

    int add(int a, int b);

    default void display() {
        System.out.println("This is Default Method");
    }

    static void info() {
        System.out.println("This is Static Method");
    }
}

public class _01FunctionalInterface {


    public static void main(String[] args) {

        Calculator c = new Calculator() {

            public int add(int a, int b) {
                return a + b;
            }
        };

        System.out.println("Addition: " + c.add(10, 20));

        c.display();

        Calculator.info();
    }
}
