package QUEUE;

import java.util.*;

public class QueueReversal {
    public static void reverse(Queue<Integer> q) {
        Stack<Integer> s = new Stack<>();

        while(!q.isEmpty()) { //Queue ke saare elements ko stack mein push karenge
            s.push(q.remove());
        }

        while(!s.isEmpty()) { //Stack ke saare elements ko Queue mein add kerenge
            q.add(s.pop()); //It will be in reverse order of the initial value
        }
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        reverse(q);
        while(!q.isEmpty()) {
            System.out.print(q.remove()+ " ");
        }
        System.out.println();
    }
}
