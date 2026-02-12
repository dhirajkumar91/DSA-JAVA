// package LINKEDLIST;

// public class Practice {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data) {
//         Node newNode = new Node(data);
//         size++;
//         if(head == null) {
//             head = tail = newNode;
//         }

//         newNode.next = head;
//         head = newNode;
//     }

//     public void addLast(int data) {
//         Node newNode = new Node(data);
//         size++;
//         if(head == null) {
//             head = tail = newNode;
//             return;
//         }

//         tail.next = newNode;
//         tail = newNode;
//         // newNode.next = null;        
//     }

//     public void add(int idx, int data) {
//         if(idx == 0) {
//             addFirst(data);
//             size++;
//             return;
//         }

//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;

//         while(i < idx-1) {
//             temp = temp.next;
//             i++;
//         }

//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     public int removeFirst() {
//         if(size == 0) {
//             System.out.println("LL is empty");
//             return Integer.MIN_VALUE;
//         }

//         else if(size == 1) {
//             int val = head.data;
//             head = tail = null;
//             size--;
//             return val;
//         }
//         int val = head.data;
//         head = head.next;
//         size--;
//         return val;
//     }

//     public int removeLast() {
//         if(size == 0) {
//             System.out.println("LL is empty");
//             return Integer.MIN_VALUE;
//         }

//         else if(size == 1) {
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }

//         Node prev = head;
//         for(int i=0; i<size-2; i++) {
//             prev = prev.next;
//         }

//         int val = prev.next.data;
//         prev.next = null;
//         tail = prev;
//         size--;
//         return val;
//     }

//     public void print() {
//         Node temp = head;
//         while(temp != null) {
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }

//         System.out.print("null");
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         Practice ll = new Practice();
//         ll.addFirst(2); 
//         ll.addFirst(1);      
//         ll.addLast(3);       
//         ll.addLast(4);
//         ll.print();

//         ll.add(2, 9);
//         ll.print();
        

//         ll.removeFirst();
//         ll.print();

//         ll.removeLast();
//         ll.print();
//         System.out.println(size);
//     }
// }





// Raverse a LL

package LINKEDLIST;

public class Practice {
    public static class Node {
        int data;
        Node next;

        public Node(int val) {
            this.data = val;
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
        newNode.next = null;
        tail = newNode;
    }

    public void add(int idx, int key) {
        if(idx == 0) {
            addFirst(key);
            return;
        }

        Node newNode = new Node(key);
        Node temp = head;
        int i = 0;
        while(i < idx-1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static void reverse() {
        Node prev = null;
        Node curr = head;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        tail = head;
        head = prev;

    }

    public static void print() {
        if(head == null) {
            System.out.println("LL is empty");
        }
        Node curr = head;
        while(curr != null) {
            System.out.print(curr.data + "->");
            curr= curr.next;
        }
        System.out.print("null");
        System.out.println();
    }
    public static void main(String[] args) {
        Practice ll = new Practice();
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        print();
        reverse();
        print();
    }
}