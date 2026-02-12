package RECURSION;
//return all the indices of any numbers
public class Occurences {
    // Brute Force O(n)
    // public static void printIndices(int arr[], int key) {
    //     for(int i=0; i<arr.length; i++) {
    //         if(arr[i] == key) {
    //             System.out.print(i+" ");
    //         }
    //     }
    // }

    // using Recursion
    public static void printIndices(int arr[], int key, int i) {
        //base case
        if(i == arr.length) {
            return;
        }

        if(arr[i] == key) {
            System.out.print(i+" ");
        }

        printIndices(arr, key, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        int key = 2;
        //printIndices(arr, key);
        printIndices(arr, key, 0);
    }
}
