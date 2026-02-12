package LINKEDLIST;

public class DeleteNthFromEnd {
    public static class Node {
        int data;
        Node next;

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

    public void deleteNthfromEnd(int n) {
        //calculate size
        int sz = 0; // sz --> size
        Node temp = head;
        while(temp != null) {
            temp = temp.next;
            sz++;
        }

        //corner case
        if(n == sz) { //if head ko hi delete karna ho kyoki last se n = suruaat se head
            head = head.next; //removeFirst operation
            return;
        }

        //sz-n
        int i = 1;
        int iToFind = sz-n;
        Node prev = head; //prev ki value suru hoti hai head se
        while(i < iToFind) { //jab tak i actual prev tak nahi pahunch jata(actual prev -> node previous to the node which we will remove)
            prev = prev.next; //prev ko badhate jayenge
            i++;
        }

        prev.next = prev.next.next; //bich ke link break ho gaya aur prev link ho gaya removed node ke next node se
        return;
    }

    public static void main(String[] args) {
        DeleteNthFromEnd ll = new DeleteNthFromEnd();
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.print();

        ll.deleteNthfromEnd(3);
        ll.print();
    }
}