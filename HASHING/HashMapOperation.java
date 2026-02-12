package HASHING;

import java.util.HashMap;
import java.util.Set;

public class HashMapOperation {
    public static void main(String[] args) {
        //Create
        HashMap<String, Integer> hm = new HashMap<>();

        //Insert - O(1)
        hm.put("India", 100);
        hm.put("China", 150);   
        hm.put("US", 50);

        System.out.println(hm);

        //Get - O(1)
        int population = hm.get("India");
        System.out.println(population); //it returns null for ivalid keys
        System.out.println(hm.get("Indonesia")); //null

        //ContainsKey - O(1)
        System.out.println(hm.containsKey("India")); //true
        System.out.println(hm.containsKey("Indonesia")); //false

        // //Remove
        // System.out.println(hm.remove("China")); // 150
        // System.out.println(hm);

        // //size
        // System.out.println(hm.size());

        // //IsEmpty
        // hm.clear(); //It makes the hm empty
        // System.out.println(hm.isEmpty());

        //Iterate
        //we can also use hm.entrySet();
        Set<String> keys = hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("Key = "+k+", value = "+hm.get(k));
        }
    }
}
