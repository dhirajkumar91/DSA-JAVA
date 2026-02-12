package LINKEDLIST;

public class LinkedList {
    public static class Node {
        int data;
        Node next;

        //constructor
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    // Add in LinkedList
    //add first - pahle se koi linkedlist hai usme naye node ko starting mein add karna hai
    // when we add node in front then we have to perform the operation with head
    public void addFirst(int data) { //O(1)
        //step1 = create new node
        Node newNode = new Node(data); //here Node is the class name
        size++;
        if(head == null) { //if the linkedlist is empty
            head = tail = newNode;
            return;
        }
        //step2 - newNode next = head => naye node ka next purane waale head ko point karega
        newNode.next = head; //link

        //step3 - head = newNode => naye node ko head bana dena hai
        head = newNode;
    }

    //add last: when we add nodes in the last we have to perform the operation with tail
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null) { //if linkedlist is empty
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void print() { // O(n)
        if(head == null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //to add data in the middle of the linkedlist
    public void add(int idx, int data) {
        if(idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data); //newNode created
        size++;
        Node temp = head;
        int i = 0;

        while(i < idx-1) { //means temp is pointing to previous node on which newNode is to be added
            temp = temp.next;
            i++;
        }

        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }

    //Removing nodes
    //remove first
    public int removeFirst() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    //remove last
    public int removeLast() {
        if(size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        //prev node : wo hoga jab i = size-2 hoga, since we have to remove the last node(i.e. n-1th node)
        Node prev = head;
        for(int i=0; i<size-2; i++) {
            prev = prev.next;
        }

        int val = prev.next.data; //tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        // ll.head = new Node(1); //linkedlist ke head mein ek data store ho gaya hai i.e. 1
        // ll.head.next = new Node(2); //head ke next mein ek data store hua hai i.e. 2
        ll.print();
        ll.addFirst(2); //adding data to linkedlist
        ll.addFirst(1);      
        ll.addLast(3);       
        ll.addLast(4);
        ll.print();

        //add to middle of LL
        ll.add(2, 9);
        ll.print();
        //System.out.println(size);
        ll.removeFirst();
        ll.print();

        ll.removeLast();
        ll.print();
        System.out.println(size);
    }
}