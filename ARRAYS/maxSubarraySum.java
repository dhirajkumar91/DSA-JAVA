// public class maxSubarraySum {

//     public static void maxSubarray_Sum(int numbers[]) {
//         int currSum = 0;
//         int maxSum = Integer.MIN_VALUE; // -infinity 
//         for(int i=0; i<numbers.length; i++) {
//             for(int j=i+1; j<numbers.length; j++) {
//                 currSum = 0;
//                 for(int k=i; k<=j; k++) {
//                     //subarray sum
//                     currSum += numbers[k];
//                 }
//                 System.out.println(currSum);
//                 if(maxSum < currSum) {
//                     maxSum = currSum;
//                 }
//             }
//         }

//         System.out.println("max sum = " + maxSum);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {1, -2, 6, -1, 3};

//         maxSubarray_Sum(numbers);
//     }
// }
// Time complexity of the above code is O(n^3) 

// Finding max sum with a better time complexity
// This approach is called Prefix sum approach

// public class maxSubarraySum {

//     public static void maxSubarray_Sum(int numbers[]) {
//         int currSum = 0;
//         int maxSum = Integer.MIN_VALUE;
//         int prefix[] = new int[numbers.length];

//         prefix[0] = numbers[0];
//         //calculate prefix array
//         for(int i=1; i<prefix.length; i++) {
//             prefix[i] = prefix[i-1] + numbers[i];
//         }

//         for(int i=0; i<numbers.length; i++) {
//             int start = i;
//             for(int j=i; j<numbers.length; j++) {
//                 int end = j;
//                 currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];

//                 if(maxSum < currSum) {
//                     maxSum = currSum;
//                 }
//             }
//         }
//         System.out.println("max sum = " + maxSum);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {1, -2, 6, -1, 3};

//         maxSubarray_Sum(numbers);
//     }
// }


//3rd approach to find the max subarray sum

// Kadane's Algorithm

public class maxSubarraySum {

    public static void kadanes(int numbers[]) {
        int ms = Integer.MIN_VALUE; // ms -> maxSum
        int cs = 0; // cs -> currSum

        for(int i=0; i<numbers.length; i++) {
            
            cs = cs + numbers[i];
            if(cs < 0) {
                cs = 0;
            }
            ms = Math.max(cs, ms);
        }
        System.out.println("our max subarray sum is : " + ms);
    }
    public static void main(String[] args) {
        int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3};

        kadanes(numbers);
    }
}