package HASHING;

import java.util.TreeSet;

public class TreeSetImple {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        ts.add("Delhi");
        ts.add("Mumbai");
        ts.add("Noida");
        ts.add("Bengaluru");

        System.out.println(ts); //prints in sorted order
    }
}
