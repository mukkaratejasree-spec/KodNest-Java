package object;
import java.util.*;
public class swap {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        Collections.swap(al, 0 , 2);
        System.out.println(al);
    }
    
}
