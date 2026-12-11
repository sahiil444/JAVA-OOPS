package UNIT_02;



import java.util.*;

public class _03ListInterface_LinkedList {

    public static void main(String[] args)
    {
        LinkedList<Integer> l1 = new LinkedList<>();
        //or
        List<Integer> list = new LinkedList<>();

        l1.add(200);
        l1.add(25);
        l1.add(56);
        l1.add(100);

        System.out.println("List: " + l1);

        l1.remove(Integer.valueOf(100));

        System.out.println("After removing 100: " + l1);

        l1.set(1, 76);

        System.out.println("After updating: " + l1);

        System.out.println("Element at index 0: "
                + l1.get(0));

        Collections.sort(l1);

        System.out.println("Sorted list: " + l1);

        Collections.sort(l1,
                Collections.reverseOrder());

        System.out.println("Reverse list: " + l1);

        if(l1.contains(100))
            System.out.println("100 is present");
        else
            System.out.println("100 is not present");

        for(int marks : l1)
        {
            System.out.print(marks + " ");
        }

        System.out.println("\nSize: " + l1.size());

        Iterator<Integer> itr = l1.descendingIterator();
        while(itr.hasNext()){
            System.out.print(itr.next() + " ");
        }

    }
}
