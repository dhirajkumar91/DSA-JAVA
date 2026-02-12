package STACK;

import java.util.ArrayList;

public class ImplementUsingArrList {
    public static class Stack {
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty() {
            return list.size() == 0; //jab bhi stack khali ho to return karega true nahi to false
        }

        //push
        public static void push(int data) {
            list.add(data);
        }

        //pop
        public static int pop() { //here int is used because us data ko delete karne se pahle ham store kar lete hain aur return kar dete hain
            if(isEmpty()) {
                return -1;
            }
            int top = list.get(list.size() - 1); //finding top element
            list.remove(list.size()-1); //removing top element
            return top;
        }

        //peek -> used to check the top element
        public static int peek() {
            if(isEmpty()) {
                return -1;
            }
            return list.get(list.size() - 1); //top element ko return karega
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) { //jab tak true nahi ho jata
            System.out.println(s.peek());
            s.pop();
        }
    }
}