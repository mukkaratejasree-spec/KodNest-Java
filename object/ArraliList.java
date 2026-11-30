package object;

import java.util.*;

public class ArraliList {
    public static void main(String[] args) {
        // Integer ArrayList demonstration
        ArrayList al1 = new ArrayList();
        al1.add(50);
        al1.add(15);
        al1.add(30);
        al1.add(40);
        al1.add(20);

        System.out.println("--- Working with Numbers (al1) ---");
        System.out.println("Before sorting: " + al1);
        Collections.sort(al1);
        System.out.println("After sorting: " + al1);
        System.out.println("Max element: " + Collections.max(al1));
        System.out.println("Min element: " + Collections.min(al1));

        // Binary Search (requires sorted list)
        int index = Collections.binarySearch(al1, 30);
        System.out.println("Index of 30: " + index);

        // Reversing the list
        Collections.reverse(al1);
        System.out.println("After reversing: " + al1);

        System.out.println();

        // String ArrayList demonstration
        ArrayList al2 = new ArrayList();
        al2.add("Raja");
        al2.add("Anu");
        al2.add("Teja");
        al2.add("Pooja");
        al2.add("Chaitu");

        System.out.println("--- Working with Strings (al2) ---");
        System.out.println("Before sorting: " + al2);
        Collections.sort(al2);
        System.out.println("After sorting (Alphabetical): " + al2);
        System.out.println("Max element: " + Collections.max(al2));
        System.out.println("Min element: " + Collections.min(al2));
    }
}
