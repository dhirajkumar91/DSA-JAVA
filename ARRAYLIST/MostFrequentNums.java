package ARRAYLIST;

import java.util.ArrayList;

//most frequent number following key.
public class MostFrequentNums {
    public static int mostFrequent(ArrayList<Integer> nums, int key) {
        int freq[] = new int[1000];

        for(int i=0; i<nums.size(); i++) {
            if(nums.get(i) == key) {
                freq[nums.get(i+1)-1]++; //now the target = nums.get(i+1)
            }
        }

        int max = Integer.MIN_VALUE;
        int ans = 0;

        for(int i=0; i<1000; i++) {
            if(freq[i] > max) {
                max = freq[i];
                ans = i+1;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(100);
        nums.add(200);
        nums.add(1);
        nums.add(100);

        System.out.println(mostFrequent(nums, 1));
    }
}
