package object;

import java.util.*;

public class ComparableDemo {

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

        void display() {
            System.out.println(roll + " " + name + " " + marks);
        }
    }

    public static void main(String[] args) {

        ArrayList<Student> al = new ArrayList<>();

        al.add(new Student(103, "Ravi", 85.5));
        al.add(new Student(101, "Teja", 90.5));
        al.add(new Student(102, "Ram", 80.5));

        Collections.sort(al);

        for (Student s : al) {
            s.display();
        }
    }
}
