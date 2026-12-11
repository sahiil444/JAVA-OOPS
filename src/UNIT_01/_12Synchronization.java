package UNIT_01;


class Counter
{
    private int count = 0;

    public synchronized void increment()
    {
        count++;
    }

    public int getCount()
    {
        return count;
    }
}

public class _12Synchronization {

    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {

            for(int i = 0; i < 1000; i++)
                counter.increment();
        });

        Thread t2 = new Thread(() ->
        {
            for(int i = 0; i < 1000; i++)
                counter.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " +
                counter.getCount());
    }
}

//------------------------------------------------METHOD-02-------------------------------------------------------------

class Counter2 {

    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

// Separate Thread class
class MyThread2 extends Thread {

    Counter2 counter;

    MyThread2(Counter2 counter) {
        this.counter = counter;
    }

    @Override
    public void run() {

        for(int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}

class Main7 {

    public static void main(String[] args) throws InterruptedException {

        Counter2 counter = new Counter2();

        MyThread2 t1 = new MyThread2(counter);
        MyThread2 t2 = new MyThread2(counter);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.getCount());
    }
}


//------------------------------------------------Ticket Booking Example ⭐⭐⭐----------------------------------------

class TicketBook {

    int seat = 2;

    public synchronized void bookTicket(String custname) {

        if(seat > 0) {
            System.out.println(custname + " booking the ticket");
            seat--;
        }
        else {
            System.out.println(custname + " not able to book seat");
        }
    }
}

// Thread class
class MyThread3 extends Thread {

    TicketBook ticket;
    String custname;

    MyThread3(TicketBook ticket, String custname) {
        this.ticket = ticket;
        this.custname = custname;
    }

    @Override
    public void run() {
        ticket.bookTicket(custname);
    }
}

class Main8 {

    public static void main(String[] args) {

        TicketBook a1 = new TicketBook();

        MyThread3 t1 = new MyThread3(a1, "Sahil");
        MyThread3 t2 = new MyThread3(a1, "manya");
        MyThread3 t3 = new MyThread3(a1, "Arishfa");

        t1.start();
        t2.start();
        t3.start();
    }
}