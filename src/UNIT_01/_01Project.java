package UNIT_01;

//Default/Non-Parameterized Constructor
class Student {

    int rollNo;
    String name;

    Student() {
        rollNo = 101;
        name = "Rahul";
    }

    void display() {
        System.out.println(rollNo);
        System.out.println(name);
    }

    public static void main(String[] args) {

        Student s = new Student();

        s.display();
    }
}

//Parameterized Constructor
class Student2 {

    int rollNo;
    String name;

    Student2(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo);
        System.out.println(name);
    }

    public static void main(String[] args) {

        Student2 s1 = new Student2(101, "Rahul");
        Student2 s2 = new Student2(102, "Aman");

        s1.display();
        s2.display();
    }
}

//Constructor Overloading
class Student3 {

    int rollNo;
    String name;

    Student3() {
        rollNo = 0;
        name = "Unknown";
    }

    Student3(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " " + name);
    }

    public static void main(String[] args) {

        Student3 s1 = new Student3();
        Student3 s2 = new Student3(101, "Rahul");

        s1.display();
        s2.display();
    }
}

// Static Method
class Test {

    static void display() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        Test.display(); // or display() also do same no need to write Class.MethodName
    }
}

//⭐ Method Overloading
class Addition {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void add(double a, double b) {
        System.out.println(a + b);
    }

    void add(int a,double b){
        System.out.println(a+b);
    }

    public static void main(String[] args) {

        Addition obj = new Addition();

        obj.add(10, 20);
        obj.add(10, 20, 30);
        obj.add(10.5, 20.5);
        obj.add(10,0.2);
    }
}

// this keyword
class Student4 {

    int rollNo;
    String name;

    Student4(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println(rollNo + " " + name);
    }

    public static void main(String[] args) {

        Student4 s1 = new Student4(101, "Rahul");
        s1.display();
    }
}


