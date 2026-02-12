package GreedyAlgo;

import java.util.ArrayList;

public class KthLargestOddNo {
    public static void main(String[] args) {
        int L = -3, R = 3, k = 1;

        ArrayList<Integer> oddNumbers = new ArrayList<>();

        // Collect all odd numbers in the range [L, R]
        for(int i = R; i>=L; i--) { // Iterate in descending order
            if(i % 2 != 0) {
                oddNumbers.add(i);
            }
        }
        
        //check if kth odd number exist
        if(k > oddNumbers.size()) {
            System.out.println(0);
        } else {
            System.out.println(oddNumbers.get(k-1)); // Get Kth largest odd number
        }
    }
}
