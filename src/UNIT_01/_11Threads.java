package UNIT_01;

//-----------------------------------------------Extending Thread class⭐⭐⭐------------------------------------------

class Multi extends Thread{
    @Override
    public void run(){
        System.out.println("thread is running...");
    }

    public static void main(String args[]){
        Multi t1 = new Multi();
        t1.start();
    }
}

//-----------------------------------------------Implementing Runnable ⭐⭐⭐------------------------------------------

class Multi3 implements Runnable {
    public void run() {
        System.out.println("thread is running...");
    }

    public static void main(String args[]) {
        Multi3 m1 = new Multi3();

        Thread t1 = new Thread(m1);

        t1.start();
    }
}

//------------------------------------------------Multiple Threads ⭐⭐⭐----------------------------------------------

class thread1 extends Thread
{
    public void run()
    {
        for(int i=1;i<=3;i++)
        {
            System.out.println("thread1 running");
        }

        System.out.println("exit thread1");
    }
}

class thread2 extends Thread
{
    public void run()
    {
        for(int i=1;i<=3;i++)
        {
            System.out.println("thread2 running");
        }

        System.out.println("exit thread2");
    }
}

class Main6
{
    public static void main(String []a)
    {
        thread1 t1 = new thread1();
        thread2 t2 = new thread2();

        t1.start();
        t2.start();
    }
}

//---------------------------------------------------sleep() Method ⭐⭐-----------------------------------------------

class TestSleep extends Thread {
    public void run() {

        for(int i=1; i<=3; i++) {

            try {

                Thread.sleep(2000);
            }

            catch(InterruptedException e) {
                System.out.println(e);
            }

            System.out.println(i + "Thread is running...");
        }
        System.out.println("Thread completed");
    }

    public static void main(String args[]) {
        TestSleep t1 = new TestSleep();
        t1.start();
    }
}

