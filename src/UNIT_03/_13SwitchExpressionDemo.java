package UNIT_03;

public class _13SwitchExpressionDemo {

    public static void main(String[] args) {

        // Example 1: Basic Switch Expression

        int day = 2;

        String result = switch (day) {

            case 1 -> "Monday";

            case 2 -> "Tuesday";

            case 3 -> "Wednesday";

            default -> "Invalid Day";
        };

        System.out.println("Day: " + result);


        // Example 2: Multiple Values

        int num = 6;

        String type = switch (num) {

            case 1, 2, 3, 4, 5 -> "Weekday";

            case 6, 7 -> "Weekend";

            default -> "Invalid";
        };

        System.out.println("Type: " + type);


        // Example 3: Multiple Statements

        int choice = 2;

        String message = switch (choice) {

            case 1 -> {
                System.out.println("Addition Selected");
                yield "Addition";
            }

            case 2 -> {
                System.out.println("Subtraction Selected");
                yield "Subtraction";
            }

            default -> {
                System.out.println("Invalid Choice");
                yield "Invalid";
            }
        };

        System.out.println("Result: " + message);
    }
}
