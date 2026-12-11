package UNIT_02;


import java.util.*;

class ListDemo
{
    public static void main(String[] args)
    {
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);

        System.out.println(list);

        System.out.println(list.get(1));

        System.out.println(list.size());

        System.out.println(list.contains(20));

        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        Collections.sort(list);

        for(int ele : list){
            System.out.print(ele + " ");
        }
        System.out.println();

        Iterator<Integer> itr = list.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next() + " ");
        }

    }
}
