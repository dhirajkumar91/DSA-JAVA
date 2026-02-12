package DP;

public class NoOfLIS {
    //first calculate LIS length
    public static int lisLength(int nums[], int prev, int i) {
        if(i == nums.length) {
            return 0;
        }
        
        int skip = lisLength(nums, prev, i+1);
        int take = 0;
        if(prev == -1 || nums[i] > nums[prev]) {
            take = 1+lisLength(nums, i, i+1);
        }

        return Math.max(skip, take);
    }

    public static int countLis(int nums[], int prev, int i, int targetLen) {
        if(i == nums.length) {
            return targetLen == 0 ? 1 : 0;
        }
        
        int count = 0;
        //skip
        count += countLis(nums, prev, i+1, targetLen);

        if(prev == -1 || nums[i] > nums[prev]) {
            count += countLis(nums, i, i+1, targetLen-1);
        }

        return count;
    }
    public static void main(String[] args) {
        int nums[] = {1, 3, 5, 4, 7};
        int maxLength = lisLength(nums, -1, 0);
        System.out.println(maxLength);
        System.out.println("Total LIS = " + countLis(nums, -1, 0, maxLength));
    }
}
