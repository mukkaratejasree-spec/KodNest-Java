package object;

import java.util.*;

public class CompareTo {

    // Defined as static nested class to avoid conflicting with Student.java in the same package
    static class Student implements Comparable<Student> {

        int roll;
        String name;
        double marks;

        Student(int roll, String name, double marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }

        @Override
        public int compareTo(Student obj) {
            if (this.roll > obj.roll) {
                return 1;
            } else if (this.roll < obj.roll) {
                return -1;
            } else {
                return 0;
            }
        }

        @Override
        public String toString() {
            return roll + " " + name + " " + marks;
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student(103, "Teja", 80.5);
        Student s2 = new Student(101, "Reka", 90.5);
        Student s3 = new Student(102, "Poori", 87.0);

        ArrayList<Student> al = new ArrayList<>();

        al.add(s1);
        al.add(s2);
        al.add(s3);

        System.out.println("Before Sorting:");
        System.out.println(al);

        Collections.sort(al);

        System.out.println("After Sorting:");
        System.out.println(al);
    }
}
