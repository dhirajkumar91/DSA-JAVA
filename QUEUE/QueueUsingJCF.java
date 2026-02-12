package QUEUE;

import java.util.*;

public class QueueUsingJCF {
    public static void main(String[] args) {
        //Queue<Integer> q = new LinkedList<>(); //or we can use ArrayDeque in place of LinkedList
        Queue<Integer> q = new ArrayDeque<>(); //it does not allow null value
        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
