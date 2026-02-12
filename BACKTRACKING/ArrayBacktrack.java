package BACKTRACKING;
//Backtracking on Arrays.
public class ArrayBacktrack {
    public static void changeArr(int arr[], int i, int val) {
        //base case
        if(i == arr.length) {
            printArr(arr);
            return;
        }
        //recursion
        arr[i] = val; //upar jaate time hamne suruaat waali value ko assign kiya i.e. 1, 2, 3, 4, 5 uske baad call laga di upar waale levels ke liye
        changeArr(arr, i+1, val+1); //jab ye call upar se wapas aayegi to iske neeche waali line execute hogi
        arr[i] = arr[i] - 2; // har index par jo bhi value hogi usme se minus 2 ho jayega (it is called backtracking step)
    }

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        changeArr(arr, 0, 1);
        printArr(arr);
    }
}