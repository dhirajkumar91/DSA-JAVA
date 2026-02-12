// We have to find unique triplets from the given array whose sums are equal to zero.

//import java.util.*;

import java.util.Arrays;

public class tripletArray {
    public static void tripletSum(int nums[]) {
        Arrays.sort(nums);

        for(int i=0; i<nums.length; i++) {
            if(i>0 && nums[i] == nums[i-1]) // skip duplicate elements
                continue;

            int left = i+1, right = nums.length-1;

            while(left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if(sum == 0) {
                    System.out.print(nums[i] + " , " + nums[left] + " , " + nums[right]);

                left++;
                right--;

                while (left < right && nums[left] == nums[left-1]) left++;
                while (left < right && nums[right] == nums[right+1]) right--;
                } else if(sum < 0) {
                    left++; // Increase sum
                }  else {
                    right--; // Decrease sum
                }
                System.out.println();
            }     
        }
    }
    
    public static void main(String[] args) {
        int nums[] = {-1, 0, 1, 2, -1, -4};
        
        tripletSum(nums);
    }
}
