package UNIT_01;


interface A {

    void showA();
}

interface B {

    void showB();
}

class C implements A, B {

    public void showA() {
        System.out.println("A");
    }

    public void showB() {
        System.out.println("B");
    }
}

public class _08MultipleInheritance_Interface {

    public static void main(String[] args) {

        C obj = new C();

        obj.showA();
        obj.showB();
    }
}