package UNIT_03;

record Student3(String name, int age, int marks) {

    // Compact Constructor
    Student3 {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid Age");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid Marks");
        }
    }

    // Custom Method
    void displayResult() {
        if (marks >= 40) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}

public class _15RecordsDemo {

    public static void main(String[] args) {

        // Creating Record Objects
        Student3 s1 = new Student3("Sahil", 20, 65);
        Student3 s2 = new Student3("Rahul", 21, 35);

        // Accessing Components
        System.out.println("Name: " + s1.name());
        System.out.println("Age: " + s1.age());
        System.out.println("Marks: " + s1.marks());

        // Custom Method
        s1.displayResult();
        s2.displayResult();

        // Automatically Generated toString()
        System.out.println(s1);

        // Automatically Generated equals()
        System.out.println(s1.equals(s2));
    }
}
