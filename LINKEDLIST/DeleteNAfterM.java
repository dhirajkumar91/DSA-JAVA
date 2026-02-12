// package LINKEDLIST;

// // Delete N Nodes After M Nodes of a Linked List (Leetcode: 1474)
// public class DeleteNAfterM { //T.C:O(n), S.C:O(1)

//     static class Node {
//         int data;
//         Node next;

//         // Constructor
//         Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     // Function to insert a node at the beginning of the linked list
//     static Node push(Node head, int new_data) {
//         Node new_node = new Node(new_data);
//         new_node.next = head;
//         return new_node;
//     }

//     // Function to print the linked list
//     static void printList(Node head) {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }
//         System.out.println("NULL");
//     }

//     // Function to delete N nodes after every M nodes
//     static void skipMdeleteN(Node head, int M, int N) {
//         Node curr = head;
//         int count;

//         while (curr != null) {
//             // Skip M nodes
//             for (count = 1; count < M && curr != null; count++) {
//                 curr = curr.next;
//             }

//             // If we've reached the end, return
//             if (curr == null) return;

//             // Start deleting N nodes
//             Node temp = curr.next;
//             for (count = 1; count < N && temp != null; count++) {
//                 temp = temp.next;
//             }

//             // Connect remaining list after deleting N nodes
//             curr.next = temp;

//             // Move curr pointer forward
//             curr = temp;
//         }
//     }

//     public static void main(String[] args) {
//         Node head = null;
//         int M = 2, N = 3;

//         // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10
//         for (int i = 10; i >= 1; i--) {
//             head = push(head, i);
//         }

//         //head = push(head, 15); //we can also add the data from this method

//         System.out.printf("M = %d, N = %d\nLinked list before deletion:\n", M, N);
//         printList(head);

//         skipMdeleteN(head, M, N);

//         System.out.printf("\nLinked list after deletion:\n");
//         printList(head);
//     }
// }




















package LINKEDLIST;

// Delete N Nodes After M Nodes of a Linked List (Leetcode: 1474)
public class DeleteNAfterM  {
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    static Node push(Node head, int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        return newNode;
    }

    static void delNAftM(Node head, int n, int m) {
        Node curr = head, temp;

        int i;
        
        while(curr != null) {
            for(i=0; i<m && curr!=null; i++) {
                curr = curr.next;
            }

            if(curr == null) {
                return;
            }

            temp = curr.next;
            for(i=0; i<n && temp!=null; i++) {
                //temp.next = null;
                temp = temp.next;
            }
            curr.next = temp;
            curr = temp;
        }
    }

    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
    public static void main(String[] args) {
        Node head = null;
        int m = 2, n = 3;

        for (int i = 10; i >= 1; i--) {
            head = push(head, i);
        }

        System.out.printf("M = %d, N = %d\nLinked list before deletion:\n", m, n);
        printList(head);

        delNAftM(head, n, m);

        System.out.printf("\nLinked list after deletion:\n");
        printList(head);
    }
}