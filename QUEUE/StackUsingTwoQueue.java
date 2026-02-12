package QUEUE;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingTwoQueue {
    static class Stack {
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        //push O(1)
        public static void push(int data) { //jo queue nonEmpty hai usi mein data ko add karwana hai
            if(!q1.isEmpty()) {
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        //remove O(n)
        public static int pop() {
            if(isEmpty()) { //checking the stack is empty or not
                System.out.println("empty stack");
                return -1;
            }
            int top = -1;

            //case 1
            if(!q1.isEmpty()) { //agar elements q1 mein hain to
                while(!q1.isEmpty()) {
                    top = q1.remove(); //top ke andar q1 ke last element ko store karwa rahe hai
                    if(q1.isEmpty()) {
                        break;
                    }
                    q2.add(top); //agar top ke andar stored value q1 ka last element nahi hai to usko add kar denge q2 mein
                }
            } else { //case 2
                while(!q2.isEmpty()) {
                    top = q2.remove(); //remove throws the head of this queue
                    if(q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }
            return top;
        }

        //peek O(n)
        public static int peek() {
            if(isEmpty()) {
                System.out.println("empty stack");
                return -1;
            }
            int top = -1;

            //case 1
            if(!q1.isEmpty()) { //agar q1 khali nahi hai to
                while(!q1.isEmpty()) { //jab tak q1 khali nahi ho jata
                    top = q1.remove(); //remove throws the head of this queue
                    q2.add(top);
                }
            } else { //case 2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }

            return top;
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}
