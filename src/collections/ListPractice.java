package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class ListPractice {

    public static void main(String[] args) {

        // 1. ArrayList: default List choice, fast index access & sorting
        List<String> names = new ArrayList<>();
        names.add("James");
        names.add("Jake");
        names.add("Albert");
        names.add("Joshua");
        names.set(1, "kent");
        names.add("Joshua");

        System.out.println(names.get(2));                  // Albert
        System.out.println(names.lastIndexOf("Joshua"));   // 5

        for (String name : names) {
            System.out.println(String.join(" ", name, name));
        }

        // 2. LinkedList: doubly-linked list, Deque ops at head/tail
        LinkedList<String> queue = new LinkedList<>();
        queue.add("JB-101");
        queue.addFirst("JB-000");
        queue.addLast("JB-999");

        System.out.println(queue.peekFirst());               // JB-000
        System.out.println(queue.pollFirst());               // JB-000
        System.out.println(queue.getLast());                 // JB-999

        // 3. Vector: legacy synchronized List (Java 1.0) - avoid in new code
        List<String> legacyVector = new Vector<>();
        legacyVector.add("V-1");
        legacyVector.add("V-2");
        System.out.println(legacyVector.size());             // 2

        // 4. Stack: legacy LIFO subclass of Vector - prefer ArrayDeque for stacks
        Stack<String> legacyStack = new Stack<>();
        legacyStack.push("STEP-1");
        legacyStack.push("STEP-2");
        System.out.println(legacyStack.peek());              // STEP-2
        System.out.println(legacyStack.pop());               // STEP-2

        // 5. Fixed-size / immutable List factories (not separate public classes, still List)
        List<String> fixedFromArray = Arrays.asList("A", "B"); // set() works, add()/remove() throw
        fixedFromArray.set(0, "A-UPDATED");
        List<String> immutableList = List.of("X", "Y");      // no nulls, no mutations

        System.out.println(fixedFromArray);
        System.out.println(immutableList);
    }
}
