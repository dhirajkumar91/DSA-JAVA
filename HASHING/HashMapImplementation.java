package HASHING;

import java.util.*;

public class HashMapImplementation {
    static class HashMap<K, V> { //<K, V> -> it is called generic type means the type is not fixed, it can be of any type
        private class Node { //Node -> HashMap ke har ek bucket ke andar jo LL ki nodes hain unka type store kara rahe hain
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; //n -> total number of nodes
        private int N;
        private LinkedList<Node> buckets[]; //N -> total number of buckets(array of LL)

        @SuppressWarnings("unchecked")
        public HashMap() { //constructor
            this.N = 4;
            this.buckets = new LinkedList[4]; //created bucket of size 4
            for(int i=0; i<4; i++) {
                this.buckets[i] = new LinkedList<>(); //created LL on each bucket
            }
        }

        private int hashFunction(K key) { //it will provide the bucket index(bi)
            int hc = key.hashCode(); //hashCode-> kisi bhi key or value ke liye uska hashcode return karta hai
            return Math.abs(hc) % N; //if hc is any negative value then convert it to positive value then take modulo to get the bi between(0 to size-1)            
        }

        public int SearchInLL(K key, int bi) { //it will return the index of LL where the data exists or to put
            LinkedList<Node> ll = buckets[bi];
            int di = 0;

            for(int i=0; i<ll.size(); i++) {
                Node node = ll.get(i);
                if(node.key == key) {
                    return di;
                }
                di++;
            }

            return -1;
        }

        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldBuck[] = buckets; //purane data ko oldBuck mein store kara rahe hai to create new bucket
            buckets = new LinkedList[N*2]; //created new bucket
            N = 2*N;
            for(int i=0; i<buckets.length; i++) {
                buckets[i] = new LinkedList<>(); //initializing with an empty LL
            }

            //ek-ek kar ke nodes ko nikalna hai aur add karna hai new bucket ke andar
            for(int i=0; i<oldBuck.length; i++) {
                LinkedList<Node> ll = oldBuck[i];
                for(int j=0; j<ll.size(); j++) {
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }

        public void put(K key, V value) { //O(lambda) -> O(1)
            int bi = hashFunction(key); //getting bucket index from hashFunction(0 to size-1)
            int di = SearchInLL(key, bi); //finding data index that kis node par data exist karta hai ya put karna hai

            if(di != -1) { //means node pahle se exist karta hai, only update the value
                Node node = buckets[bi].get(di);
                node.value = value; //updated
            } else {
                buckets[bi].add(new Node(key, value));
                n++;
            }

            //for rehashing
            double lambda = (double)n/N;
            if(lambda > 2.0) { //here 2.0 = k -> threshold value, isko cross karega to rehashing hoga
                rehash();
            }
        }

        public boolean containsKey(K key) { //O(1)
            int bi = hashFunction(key); 
            int di = SearchInLL(key, bi); 

            if(di != -1) { //valid
                return true;
            } else {
                return false;
            }
        }

        public V remove(K key) { //O(1)
            int bi = hashFunction(key); 
            int di = SearchInLL(key, bi);

            if(di != -1) { 
                Node node = buckets[bi].get(di);
                n--;
                return node.value;
            } else {
                return null;
            }
        }

        public V get(K key) { //O(1)
            int bi = hashFunction(key); 
            int di = SearchInLL(key, bi); 

            if(di != -1) { 
                Node node = buckets[bi].get(di);
                return node.value;
            } else {
                return null;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0; i<buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];
                for(Node node : ll) {
                    keys.add(node.key);
                }
            }

            return keys;
        }

        public boolean isEmpty() {
            return n == 0;
        }
    }
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        ArrayList<String> keys = hm.keySet();
        for (String key : keys) {
            System.out.println(key);
        }

        System.out.println(hm.get("India"));
        System.out.println(hm.remove("India"));
        System.out.println(hm.get("'India"));
    }
}
