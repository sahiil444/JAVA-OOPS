package UNIT_02;


import java.util.SortedSet;
import java.util.TreeSet;

public class _10SortedSetInterface {
    public static void main(String[] args) {

        SortedSet<Integer> numbers = new TreeSet<>();

        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);
        numbers.add(3);

        System.out.println("SortedSet of numbers: " + numbers);

        System.out.println("First element: " + numbers.first());

        System.out.println("Last element: " + numbers.last());

        SortedSet<Integer> subset = numbers.subSet(2, 5);

        System.out.println("Subset from 2 to 5: " + subset);

        System.out.print("Iterating over the SortedSet: ");

        for (Integer number : numbers) {
            System.out.print(number + " ");
        }
    }
}

