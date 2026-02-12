// public class repeatNum {

//     public static boolean repeatNumber(int numbers[]) {
//         for(int i=0; i<numbers.length; i++) {
//             for(int j=i+1; j<numbers.length; j++) {
//                 if(numbers[i] == numbers[j]) {
//                     return true;
//                 }
//             }
//         } 
//         return false;
//     }
//     public static void main(String[] args) {
//         int numbers[] = {1, 2, 3, 1};
//         System.out.println(repeatNumber(numbers));;
//     }
// }
// Time complexity = O(n^2)

// With better time complexity we can write it using (Sets)
// In this case T.C. = O(n)

import java.util.HashSet;

public class repeatNum {

    public static boolean containsDuplicate(int nums[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            if(set.contains(nums[i])) {
                return true;
            } else {
                set.add(nums[i]);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 1};

        System.out.println(containsDuplicate(nums));
    }
}