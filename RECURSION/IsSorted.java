package RECURSION;
// To check that the given array is sorted or not using recursion
// T.C = O(n) and S.C = O(n)
public class IsSorted {

    public static boolean isSorted(int arr[], int i) {
        if(i == arr.length-1) { // base case
            return true;
        }

        if(arr[i] > arr[i+1]) {
            return false;
        }

        return isSorted(arr, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        System.out.println(isSorted(arr, 0)); // here i represents the starting index
    }
}
