package object;

import java.util.*;

public class Binarysearch {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);

        int result = Collections.binarySearch(al, 50); // key = 50
        if (result >= 0) {
            System.out.println("Element found at index : " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
