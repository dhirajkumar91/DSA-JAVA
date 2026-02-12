package QUEUE;
//Circular Queue using array
public class CircularQueue {
    static class Queue {
        static int arr[];
        static int size;
        static int rear;
        static int front;

        //constructor
        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        public static boolean isEmpty() { //means if rear ki value -1 hai iska matlab queue khali hai
            return front == -1 && rear == -1;
        }

        public static boolean isFull() {
            return (rear + 1)%size == front;
        }

        //add
        public static void add(int data) {
            if(isFull()) {
                System.out.println("Queue is full");
                return;
            }
            
            //adding 1st element
            if(front == -1) {
                front = 0; //when 1st element is added
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        //remove
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int result = arr[front];
            
            //when the queue has only 1 element left means rear aur front ek hi index par honge
            if(rear == front) {
                rear = front = -1;
            } else {
               front = (front + 1) % size; 
            }
            return result;
        }

        //peek
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return arr[front];
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove()); //to understand it take an array of size 3 in which 1 2 3 are there initially then apply the concept of circular queue
        q.add(4);
        System.out.println(q.remove());
        q.add(5);
        //output: 1 2 3 4 5
        while(!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}