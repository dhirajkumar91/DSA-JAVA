package ARRAYLIST;

import java.util.ArrayList;

public class DefineArrayList {
    public static void main(String[] args) {
        //same as in oops we write --> ClassName objectName = new ClassName();
        ArrayList<Integer> list = new ArrayList<>(); //here Integer is the class
        @SuppressWarnings("unused")
        ArrayList<String> list2 = new ArrayList<>(); //String is a class
        @SuppressWarnings("unused")
        ArrayList<Boolean> list3 = new ArrayList<>(); //Boolean is a class
        
        //Operations on ArrayList

        //Add Element - O(1)
        list.add(1); 
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(0, 9); // O(n)

        System.out.println(list);

        //Get Operation - O(1)
        int element = list.get(2);
        System.out.println(element);

        //Remove/Delete Element - O(n)
        list.remove(1);
        System.out.println(list);

        //Set Element at index - O(n)
        list.set(1, 10);
        System.out.println(list);
        
        //Contains elements - O(n)
        System.out.println(list.contains(10)); //10 exists in the list
        System.out.println(list.contains(15)); //15 does not exist in the list
    }
}
