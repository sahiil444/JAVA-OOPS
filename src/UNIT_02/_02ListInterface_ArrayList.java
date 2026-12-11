package UNIT_02;


import java.util.*;

public class _02ListInterface_ArrayList {

    public static void main(String args[])
    {
        List<String> list = new ArrayList<String>();
        ArrayList<Integer> list1 = new ArrayList<>();

        list.add("Mango");
        list.add("Apple");
        list.add("Banana");
        list.add("Grapes");
        list.remove(1);

        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(25);
        list1.remove(Integer.valueOf(10));

        for(String fruit : list)
        {
            System.out.print(fruit + " ");
        }
        System.out.println();


        for(int ele : list1)
        {
            System.out.print(ele + " ");
        }
        System.out.println();



        list.add(0, "printer");

        list.addFirst("speaker");

        list.addLast("monitor");

        list.remove("Mango");

        list.remove(1);

        list.removeFirst();

        list.removeLast();


        Collections.sort(list);

        Iterator<String> itr = list.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next() + " ");
        }


    }
}