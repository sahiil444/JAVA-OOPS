package UNIT_01;


interface Payment {

    // Constant (public static final by default)
    double TAX = 0.18;

    // Abstract method
    void pay();

    // Default method
    default void paymentStatus() {
        System.out.println("Payment Successful");
    }

    // Static method
    static void paymentInfo() {
        System.out.println("Online Payment System");
    }
}

// Implementing class
class UPI implements Payment {

    // Instance variable
    String user;

    // Static variable
    static int count = 0;

    // Constructor
    UPI(String user) {
        this.user = user;
        count++;
    }

    // Implementing abstract method
    @Override
    public void pay() {
        System.out.println(user + " paid using UPI");
    }

    // Overriding default method
    @Override
    public void paymentStatus() {
        System.out.println("UPI Payment Completed");
    }

    // Normal method
    void showTax() {
        System.out.println("Tax: " + TAX);
    }
}

public class _07Interface {

    public static void main(String[] args) {

        UPI u = new UPI("Sahil");

        u.pay();
        u.paymentStatus();
        u.showTax();

        Payment.paymentInfo();

        System.out.println("Total Payments: " + UPI.count);
        System.out.println("Tax Constant: " + Payment.TAX);
    }
}