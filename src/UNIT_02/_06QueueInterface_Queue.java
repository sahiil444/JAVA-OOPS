package UNIT_02;


import java.util.*;

public class _06QueueInterface_Queue {

    public static void main(String []args)
    {
        Queue<String> q1 = new LinkedList<>();
        //or
        Queue<Integer> q2 = new ArrayDeque<>();

//        Queue<Integer> q = new Queue<>();
        // cannot do this coz Queue is interface

        q1.add("apple");
        q1.offer("mango");
        q1.add("orange");

        System.out.println("fruits queue: " + q1);

        q1.remove();

        System.out.println("updated queue: " + q1);

        q1.poll();

        System.out.println(q1.peek());
    }
}
