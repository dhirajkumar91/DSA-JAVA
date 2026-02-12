// package RECURSION;

// public class LastOccurence {
//     public static int lastOccurence(int arr[], int key, int i) {
//         if(i == arr.length) { // base case
//             return -1;
//         }
//         int isFound = lastOccurence(arr, key, i+1);
//         // if(isFound != -1) {
//         //     return isFound;
//         // }
//         // // check with self
//         // if(arr[i] == key) {
//         //     return i;
//         // }
//         // or
//         if(isFound == -1 && arr[i] == key) {
//             return i;
//         }
//         return isFound;
//     }
//     public static void main(String[] args) {
//         int arr[] = {3, 5, 6, 2, 9, 7, 0, 9};
//         System.out.println(lastOccurence(arr, 9, 0));
//     }
// }


// or

package RECURSION;

public class LastOccurence {
    public static int lastOccurrence(int arr[], int key, int i) {
        if (i < 0) { // base case (when index goes negative)
            return -1;
        }
        if (arr[i] == key) { // if key is found, return index
            return i;
        }
        return lastOccurrence(arr, key, i - 1); // check previous index
    }

    public static void main(String[] args) {
        int arr[] = {3, 5, 6, 2, 9, 7, 0, 9};
        System.out.println(lastOccurrence(arr, 9, arr.length - 1)); // Output: 7
    }
}