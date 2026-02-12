package ARRAYLIST;

import java.util.ArrayList;

public class MaximumElement {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2); 
        list.add(5);
        list.add(8);
        list.add(6);
        list.add(9);
        // O(n)
        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size(); i++) {
            // if(max < list.get(i)) {
            //     max = list.get(i);
            // }
            //or
            max = Math.max(max, list.get(i));
        }
        System.out.println("max element is "+max);
    }
}
