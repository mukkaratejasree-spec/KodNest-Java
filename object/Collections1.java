package object;

import java.util.*;

public class Collections1 {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(1, "Anu");
        hm.put(2, "Raju");
        hm.put(3, "Vijay");
        hm.put(4, "Zooni");
        System.out.println(hm);

        studentMapDemo();
    }

    static class Student {
        int roll;
        String name;
        double marks;

        Student(int roll, String name, double marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return roll + " " + name + " " + marks;
        }
    }

    static void studentMapDemo() {
        Student s1 = new Student(1, "Teja", 78.5);
        Student s2 = new Student(2, "Rekha", 85.9);
        Student s3 = new Student(3, "Poori", 90.5);

        HashMap<Integer, Student> hm = new HashMap<>();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);
        System.out.println(hm);

        System.out.println("Keys....");
        Set<Integer> res1 = hm.keySet();
        Iterator<Integer> itr1 = res1.iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }

        System.out.println("Values.....");
        Collection<Student> res2 = hm.values();
        Iterator<Student> itr2 = res2.iterator();
        while (itr2.hasNext()) {
            System.out.println(itr2.next());
        }

        System.out.println("Key values....");
        Set<Map.Entry<Integer, Student>> res3 = hm.entrySet();
        Iterator<Map.Entry<Integer, Student>> itr3 = res3.iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());
        }

        System.out.println(hm.get(1));
        System.out.println(hm.containsKey(3));
        System.out.println(hm.get(10));
    }
}
