package ARRAYLIST;

import java.util.ArrayList;
//either increasing or decreasing
public class MonotonicArrList {
    public static boolean isMonotonic(ArrayList<Integer> list) {
        boolean increasing = true;
        boolean decreasing = true;
        for(int i=0; i<list.size()-1; i++) {
            if(list.get(i) > list.get(i+1)) {
                increasing = false;
            }
            if(list.get(i) < list.get(i+1)) {
                decreasing = false;
            }
        }

        return increasing || decreasing;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);

        System.out.println(isMonotonic(list));
    }
}
