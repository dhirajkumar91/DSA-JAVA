package HEAPS;

import java.util.Comparator;
import java.util.PriorityQueue;
// to compare the objects in Priority Queue
public class PQforObjects {
    static class Student implements Comparable<Student> { //defined comparable interface to compare the objects of class Student
        String name;
        int rank;

        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        //overriding the Student class functions so that their objects can compare
        @Override
        public int compareTo(Student s2) {
            return this.rank - s2.rank;  // comparing on the basis of rank (obj1 - obj2)
        }
    }
    public static void main(String[] args) {
        //PriorityQueue<Student> pq = new PriorityQueue<>();
        PriorityQueue<Student> pq = new PriorityQueue<>(Comparator.reverseOrder()); //for reverse order

        pq.add(new Student("A", 4));
        pq.add(new Student("B", 5));
        pq.add(new Student("C", 2));
        pq.add(new Student("D", 12));

        while(!pq.isEmpty()) {
            System.out.println(pq.peek().name + " -> " + pq.peek().rank);
            pq.remove();
        }
    }
}
