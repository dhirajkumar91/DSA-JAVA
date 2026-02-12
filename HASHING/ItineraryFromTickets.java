package HASHING;

import java.util.HashMap;

public class ItineraryFromTickets {
    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String, String> revMap = new HashMap<>(); //to -> from

        for(String key : tickets.keySet()) {
            revMap.put(tickets.get(key), key); //added the key-value of tickets in reverse order to make it to->from
        }

        for(String key : tickets.keySet()) {
            if(!revMap.containsKey(key)) { //wo key jo tickets mein exist karti hai lekin revMap mein exist nahi karti
                return key; //this will be the starting point
            }
        }

        return null;
    }
    public static void main(String[] args) { //O(n)
        HashMap<String, String> tickets = new HashMap<>(); //from -> to
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        String start = getStart(tickets);
        System.out.print(start);
        for(String key : tickets.keySet()) {
            System.out.print(" -> " + tickets.get(start));
            start = tickets.get(start);
        }

        System.out.println();
    }
}
