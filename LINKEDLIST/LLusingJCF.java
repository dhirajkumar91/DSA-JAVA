package LINKEDLIST;
import java.util.LinkedList;
//using Java Collections Framework(JCF)
public class LLusingJCF {
    public static void main(String[] args) {
        //create LinkedList
        LinkedList<Integer> ll = new LinkedList<>();

        //add data
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);

        //print
        System.out.println(ll);

        //remove
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll);
    }
}
