package UNIT_03;

public class _14TextBlocksDemo {

    public static void main(String[] args) {

        // Example 1: Normal String

        String oldString = "Hello Java\n" +
                "Welcome to OOP\n" +
                "Learning Java";

        System.out.println("Normal String:");
        System.out.println(oldString);


        // Example 2: Text Block

        String message = """
                Hello Java
                Welcome to OOP
                Learning Java
                """;

        System.out.println("\nText Block:");
        System.out.println(message);


        // Example 3: HTML using Text Block

        String html = """
                <html>
                    <body>
                        <h1>Hello Sahil</h1>
                        <p>Learning Java 15</p>
                    </body>
                </html>
                """;

        System.out.println("\nHTML:");
        System.out.println(html);


        // Example 4: Text Block with Escape Sequence

        String info = """
                Name: Sahil
                Course: B.Tech CSE
                Language: Java\tProgramming
                """;

        System.out.println("\nStudent Information:");
        System.out.println(info);
    }
}