package DAA;

public class KthElementReverse {
    //In this question we have to reverse the node in the pair of 5-5 nodes each.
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

    public static Node kthReverse(Node head, int k) { //k=5
        if(head == null) {
            return null;
        }

        Node prev = null;
        Node curr = head;
        Node next = null;
        int i = 0;

        while(curr != null && i < k) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            i++;
        }

        //for remaining nodes after 5 nodes
        if(next != null) {
            head.next = kthReverse(next, k);
        }

        return prev;
    }
    
    public static void print() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
        System.out.println();
    }
    public static void main(String[] args) {
        KthElementReverse ll = new KthElementReverse();
        for(int i=20; i>0; i--) {
            ll.addFirst(i);
        }
        print();  
        head = kthReverse(head, 5);
        print();
    }
}
