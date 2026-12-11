package UNIT_02;

import java.util.*;

public class _09SetInterface_linkedHashSet {

    public static void main(String[] args)
    {
        LinkedHashSet<String> set = new LinkedHashSet<>();

        set.add("Java");
        set.add("T");
        set.add("Point");
        set.add("Good");
        set.add("Website");
        set.add("Website");

        System.out.println(set);

        System.out.println(set.remove("Good"));

        System.out.println(set);

        System.out.println(set.remove("For"));
    }
}
