package UNIT_01;

//public class _10ExceptionHandling_ZeroDivisionError {
class Main {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println(result);
        }

        catch (ArithmeticException e) {
            System.out.println("Exception handled");
        }

        finally {
            System.out.println("Finally executed");
        }

        System.out.println("Program continues");
    }
}

//----------------------------------------------Multiple Catch Blocks ⭐⭐⭐-------------------------------------------

class Main2 {

    public static void main(String[] args) {

        try {

            int a = 10 / 0;

        }
        catch (ArithmeticException e) {

            System.out.println("Arithmetic Exception");
        }
        catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Array Exception");
        }
        catch (Exception e) {

            System.out.println("General Exception");
        }
    }
}

//--------------------------------------------------throw Keyword ⭐⭐⭐-----------------------------------------------

class Main3 {

    public static void main(String[] args) {

        int age = 15;

        if (age < 18) {
            throw new ArithmeticException(
                    "Person is not eligible to vote"
            );
        }

        System.out.println("Eligible to vote");
    }
}

//------------------------------------------------throws Keyword ⭐⭐⭐------------------------------------------------

class Main4 {

    static void checkAge(int age)
            throws ArithmeticException {

        if (age < 18) {
            throw new ArithmeticException(
                    "Not eligible"
            );
        }

        System.out.println("Eligible");
    }

    public static void main(String[] args) {

        try {
            checkAge(15);
        }
        catch (ArithmeticException e) {
            System.out.println(e);
        }
    }
}

//--------------------------------------------------⭐ User-Defined Checked Exception----------------------------------

class AgeException extends Exception {

    AgeException(String msg) {
        super(msg);
    }
}

class Main5 {

    static void checkAge(int age)
            throws AgeException {

        if (age < 18) {
            throw new AgeException(
                    "Age must be 18 or above"
            );
        }

        System.out.println(
                "You are eligible to vote."
        );
    }

    public static void main(String[] args) {

        try {
            checkAge(15);
        }
        catch (AgeException e) {
            System.out.println(e.getMessage());
        }
    }
}

//-------------------------------------------------⭐⭐⭐ Most Important Scenario--------------------------------------

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class BankAccount2 {

    int accountNumber;
    double balance;

    BankAccount2(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {

            throw new InsufficientBalanceException(
                    "Insufficient balance"
            );
        }

        balance = balance - amount;

        System.out.println(
                "Current balance: " + balance
        );

        System.out.println(
                "Withdrawal successful"
        );
    }

    public static void main(String[] args) {

        BankAccount2 obj = new BankAccount2(234, 5000);

        try {
            obj.withdraw(4000);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(e);
        }
    }
}
