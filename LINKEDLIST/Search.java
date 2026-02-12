package LINKEDLIST;
//Search for a key in a linked list. Return the position where it is found.
public class Search {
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

    public void addFirst(int data) {
        Node newNode = new Node(data);

        if(head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    //to add node in the middle of the LL
    public void addMiddle(int idx, int data) {
        if(idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;

        while(i < idx-1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void print() {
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

    //iterative search
    public int itrSearch(int key) { //O(n)
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if(temp.data == key) { //key found
                return i;
            }
            temp = temp.next;
            i++;
        }

        //key not found
        return -1;
    }

    // Recursive Search
    public int helper(Node head, int key) { // O(n)
        // base case
        if(head == null) {
            return -1;
        }

        if(head.data == key) {
            return 0; // jab bhi key head ke data par hogi to index 0 hoga
        }
        int idx = helper(head.next, key); //tracking if helper method head ke next mein ya baaki ke linked list mein dhundh pata hai key ko ya nahi
        if(idx == -1) { //agar nahi dhundh paya to index -1 ho jayega
            return -1;
        }

        return idx+1; // agar dhundh liya to us case mein hamein return karna hai index + 1 ko kyoki upar waale level ya head ke next ne jo bhi index return kiya hai wo sahi index nahi hai kyoki original head to uske pahle wala tha 
    }

    public int recSearch(int key) {
        return helper(head, key);
    }

    public static void main(String[] args) {
        Search ll = new Search();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

        ll.print();

        ll.addMiddle(2, 78);
        ll.print();

        System.out.println(ll.itrSearch(3));
        System.out.println(ll.itrSearch(10));

        System.out.println(ll.recSearch(78));
    }
}