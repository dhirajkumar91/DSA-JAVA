package QUEUE;

import java.util.*;
public class FrontMiddleBack {
    Deque<Integer> left = new LinkedList<>();
    Deque<Integer> right = new LinkedList<>();

    private void balance() {
        if (left.size() > right.size() + 1) {
            right.addFirst(left.removeLast());
        } else if (right.size() > left.size()) {
            left.addLast(right.removeFirst());
        }
    }

    public void pushFront(int val) {
        left.addFirst(val);
        balance();
    }

    public void pushMiddle(int val) {
        if (left.size() <= right.size()) {
            left.addLast(val);
        } else {
            right.addFirst(left.removeLast());
            left.addLast(val);
        }
        balance();
    }

    public void pushBack(int val) {
        right.addLast(val);
        balance();
    }

    public int popFront() {
        if (left.isEmpty() && right.isEmpty()) return -1;
        int val = left.isEmpty() ? right.removeFirst() : left.removeFirst();
        balance();
        return val;
    }

    public int popMiddle() {
        if (left.isEmpty() && right.isEmpty()) return -1;
        int val = left.removeLast();
        balance();
        return val;
    }

    public int popBack() {
        if (left.isEmpty() && right.isEmpty()) return -1;
        int val = right.isEmpty() ? left.removeLast() : right.removeLast();
        balance();
        return val;
    }
    public static void main(String[] args) {
        
    }
}
