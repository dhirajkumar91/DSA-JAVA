package HASHING;

import java.util.HashSet;

public class HashSetImple {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        //add -> O(1)
        set.add(1);
        set.add(2);
        set.add(4);
        set.add(2);
        set.add(1);

        System.out.println(set);
        System.out.println(set.size());

        //remove -> O(1)
        set.remove(2);

        //contains -> O(1)
        if(set.contains(2)) {
            System.out.println("set contains 2");
        }

        set.clear();
        System.out.println(set.size());
        System.out.println(set.isEmpty());
    }
}
