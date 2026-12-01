package object;
import java.util.*;
public class freuquncy {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        al.add(60);
        al.add(70);
        al.add(80);
        al.add(90);
        int count = Collections.frequency(al, 10);
        System.out.println("Frequency is : " + count);
    }
    
}
