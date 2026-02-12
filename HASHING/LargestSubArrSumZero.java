package HASHING;

import java.util.HashMap;

//We have to find the largest subarray with sum = 0;
public class LargestSubArrSumZero {
    public static void main(String[] args) { //O(n)
        int arr[] = {15, -2, 2, -8, 1, 7, 10, 23};

        HashMap<Integer, Integer> map = new HashMap<>(); //contains (sum, idx)

        int sum = 0;
        int len = 0; //length of the subarray

        for(int j=0; j<arr.length; j++) {
            sum += arr[j];
            if(map.containsKey(sum)) {
                len = Math.max(len, j-map.get(sum));
            } else {
                map.put(sum, j);
            }
        }

        System.out.println("largest subarray with sum = 0 is " + len);
    }
}
