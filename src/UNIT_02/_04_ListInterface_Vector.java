package UNIT_02;


import java.util.Vector;

public class _04_ListInterface_Vector {

    public static void main(String[] args)
    {
        Vector<String> animals = new Vector<>();

        animals.addElement("Tiger");
        animals.addElement("Lion");
        animals.addElement("Elephant");
        animals.addElement("Deer");

        animals.add("Panther");

        System.out.println("Vector: " + animals);

        System.out.println(
                "Element at index 1: " +
                        animals.elementAt(1)
        );

        System.out.println(
                "First element: " +
                        animals.firstElement()
        );

        System.out.println(
                "Last element: " +
                        animals.lastElement()
        );

        animals.removeElement("Lion");

        System.out.println(
                "After removeElement(): " +
                        animals
        );

        animals.removeElementAt(1);

        System.out.println(
                "After removeElementAt(1): " +
                        animals
        );

        animals.removeAllElements();

        System.out.println(
                "After removeAllElements(): " +
                        animals
        );

        System.out.println(
                "Size: " + animals.size()
        );

        System.out.println(
                "Capacity: " + animals.capacity()
        );
    }
}
