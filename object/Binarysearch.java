package object;
import java.util.*;
public class Binarysearch {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        int result = Collections.binarySearch(al,50);//k= 50;
        System.out.println("Element found at index : " + result);

    }
    
}
