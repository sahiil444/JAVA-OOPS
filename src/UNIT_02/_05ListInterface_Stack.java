package UNIT_02;

import java.util.*;

public class _05ListInterface_Stack {

    public static void main(String[] args)
    {
        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        System.out.println(stack);

        System.out.println(
                "Top element: " + stack.peek()
        );

        System.out.println(
                "Popped element: " + stack.pop()
        );

        System.out.println(
                "Stack after pop: " + stack
        );

        System.out.println(
                "Search Python: " + stack.search("Python")
        );

        System.out.println(
                "Stack size: " + stack.size()
        );

        System.out.println(
                "Is stack empty? " + stack.empty()
        );
        System.out.println(
                "Is stack empty? " + stack.isEmpty()
        );
    }
}
