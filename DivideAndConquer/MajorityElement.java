package DivideAndConquer;
//Given an array nums of size n, returnthe majority element. (MEDIUM)

import java.util.Arrays;

@SuppressWarnings("unused")
public class MajorityElement {

    //approach-1: Brute Force T.C-->O(n^2)
    // public static int majorityElement(int nums[]) {
    //     int majorityCount = nums.length/2;
    //     for(int i=0; i<nums.length; i++) {
    //         int count = 0;
    //         for(int j=0; j<nums.length; j++) {
    //             if(nums[i] == nums[j]) {
    //                 count++;
    //             }
    //         }
    //         if(count > majorityCount) {
    //             return nums[i];
    //         }
    //     }
    //     return -1;
    // }

    //approach-2: Sorting approach T.C:O(nlogn), S.C:O(1)
    // public static int majorityElement(int nums[]) {
    //     Arrays.sort(nums); //sort the array
    //     return nums[nums.length/2]; // return the middle element
    // }

    //approach-3: using divide&conquer
    public static int countInRange(int nums[], int num, int lo, int hi) {
        int count = 0;
        for(int i=lo; i<=hi; i++) {
            if(nums[i] == num) {
                count++;
            }
        }
        return count;
    }
    public static int majorityElementRec(int nums[], int lo, int hi) {
        //base case: the only element in an array of size 1 is the majority element
        if(lo == hi) {
            return nums[lo];
        }

        //recurse on left and right halves of this slice
        int mid = lo + (hi-lo)/2;
        int left = majorityElementRec(nums, lo, mid);
        int right = majorityElementRec(nums, mid+1, hi);

        //if the two halves agree on the majority element, return it
        if(left == right) {
            return left;
        }

        //otherwise, count each element and return the "winner".
        int leftCount = countInRange(nums, left, lo, hi);
        int rightCount = countInRange(nums, right, lo, hi);

        return leftCount > rightCount ? left : right;
    }

    public static int majorityElement(int nums[]) {
        return majorityElementRec(nums, 0, nums.length-1);
    }
    public static void main(String[] args) {
        int nums[] = {2, 2, 1, 1, 1, 2, 2};
        System.out.println(majorityElement(nums));
    }
}
