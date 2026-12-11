package UNIT_02;


import java.util.*;

public class _07SetInterface_Set {

    public static void main(String[] args)
    {
        HashSet<Integer> s1 = new HashSet<>();

        s1.add(24);
        s1.add(50);
        s1.add(26);
        s1.add(100);
        s1.add(26);       // duplicate

        System.out.println(s1);

        LinkedHashSet<Integer> s2 = new LinkedHashSet<>();

        s2.add(24);
        s2.add(50);
        s2.add(26);
        s2.add(100);

        System.out.println(s2);

        TreeSet<Integer> s3 = new TreeSet<>();

        s3.add(24);
        s3.add(50);
        s3.add(26);
        s3.add(100);

        System.out.println(s3);
    }
}
