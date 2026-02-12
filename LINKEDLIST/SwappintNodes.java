package LINKEDLIST;
// We have a linkedlist and two keys in it, swap nodes for two given keys. Nodes should be swapped by changing links. 
// Swapping data of nodes may be expensive in many situations when data contains many fields. It may be assumed that all 
// keys in the linked list are distinct
public class SwappintNodes {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public int helper(Node head, int key) {
        //base case
        if(head == null) {
            return -1;
        }

        if(head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1) {
            return -1;
        }
        return idx+1;
    }

    public int recSearch(int key) {
        return helper(head, key);
    }
    public static void main(String[] args) {
        
    }
}
