package RECURSION;
// Write a funciton to find the first occurence of an element in an array.
public class FirstOccurence {
    public static int firstOccurence(int arr[], int key, int i) {
        if(i == arr.length) { // base case
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }

        return firstOccurence(arr, key, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {3, 5, 6, 2, 9, 7, 0, 9};
        System.out.println(firstOccurence(arr, 9, 0));
    }
}
