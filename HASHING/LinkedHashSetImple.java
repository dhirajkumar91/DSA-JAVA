package HASHING;

import java.util.LinkedHashSet;

public class LinkedHashSetImple {
    public static void main(String[] args) {
        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("Delhi");
        lhs.add("Mumbai");
        lhs.add("Noida");
        lhs.add("Bengaluru");

        System.out.println(lhs); //maintains the order of insertion
        
    }
}
