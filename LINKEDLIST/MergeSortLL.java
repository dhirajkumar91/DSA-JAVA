package LINKEDLIST;

public class MergeSortLL { //O(nlogn)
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

    private Node getMid(Node head) {
        Node slow = head;
        Node fast = head;
        Node prev = null; // To keep track of the node before mid

        while(fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        return prev; //mid node
    }

    private Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1); //it will store merged data
        Node temp = mergedLL; //it will compare head1 and head2 data, the smaller data will be stored in the mergedLL

        while (head1 != null && head2 != null) {
            if(head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        //bache hue elements ke liye
        while(head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next; //next is used to remove -1 from the mergedLL
    }

    public Node mergeSort(Node head) {
        //base case
        if(head == null || head.next == null) {
            return head;
        }
        //find mid
        Node mid = getMid(head);

        //left & right MergeSort
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        //merge
        return merge(newLeft, newRight);
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);

        if(head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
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
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        MergeSortLL ll = new MergeSortLL();
        
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);
        //5->4->3->2->1

        ll.print();
        ll.head = ll.mergeSort(ll.head);
        ll.print();
    }
}
