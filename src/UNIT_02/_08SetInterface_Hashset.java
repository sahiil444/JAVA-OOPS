package UNIT_02;



import java.util.*;

public class _08SetInterface_Hashset {
    public static void main(String args[])
    {
        HashSet<String> set = new HashSet<>();

        set.add("One");
        set.add("Two");
        set.add("Three");
        set.add("Four");
        set.add("Five");
        set.add("Five");

        Iterator<String> i = set.iterator();

        while(i.hasNext())
        {
            System.out.println(i.next());
        }

        for(String ele : set){
            System.out.print(ele + " ");
        }
    }
}
