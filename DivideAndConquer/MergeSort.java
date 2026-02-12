// package DivideAndConquer;

// // T.C = O(nlogn), S.C = O(n)-->because we have taken temp array of size n
// public class MergeSort {
//     public static void printArr(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     }

//     public static void mergeSort(int arr[], int si, int ei) {
//         // base case
//         if (si >= ei) {
//             return;
//         }
//         // kaam
//         int mid = si + (ei - si) / 2; // (si+ei)/2
//         mergeSort(arr, si, mid); // left part
//         mergeSort(arr, mid + 1, ei); // right part
//         merge(arr, si, mid, ei);
//     }

//     public static void merge(int arr[], int si, int mid, int ei) {
//         // let left(0,3)=4 right(4,6)=3 --> 4+3=7 --> si-ei+1 --> 6-0+1=7=size of
//         // temporary array
//         int temp[] = new int[ei - si + 1];
//         int i = si; // iterator for left part
//         int j = mid + 1; // iterator for right part
//         int k = 0; // iterator for temp arr
    
//         while (i <= mid && j <= ei) {
//             if (arr[i] < arr[j]) { //comparison
//                 temp[k] = arr[i];
//                 i++; 
//             } else {
//                 temp[k] = arr[j];
//                 j++; 
//             }
//             k++;
//         }

//         // Copy remaining elements from the left half
//         while (i <= mid) {
//             temp[k++] = arr[i++];
//         }

//         // Copy remaining elements from the right half
//         while (j <= ei) {
//             temp[k++] = arr[j++];
//         }

//         // copy temp to original arr
//         for (k = 0, i = si; k < temp.length; k++, i++) {
//             arr[i] = temp[k];
//         }
//     }

//     public static void main(String[] args) {
//         int arr[] = { 6, 3, 9, 5, 2, 8 };
//         mergeSort(arr, 0, arr.length - 1);
//         printArr(arr);
//     }
// } 

// Merge sort program to count total inversions.
package DivideAndConquer;

// T.C = O(nlogn), S.C = O(n)-->because we have taken temp array of size n
public class MergeSort {
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int mergeSort(int arr[], int si, int ei) {
        // base case
        if (si >= ei) {
            return 0;
        }
        // kaam
        int mid = si + (ei - si) / 2; // (si+ei)/2
        int mergeLeft = mergeSort(arr, si, mid); // left part
        int mergeRight = mergeSort(arr, mid + 1, ei); // right part
        int mergeLeftAndRight = merge(arr, si, mid, ei);

        return mergeLeft+mergeRight+mergeLeftAndRight;        
    }

    public static int merge(int arr[], int si, int mid, int ei) {
        // let left(0,3)=4 right(4,6)=3 --> 4+3=7 --> si-ei+1 --> 6-0+1=7=size of
        // temporary array
        int temp[] = new int[ei - si + 1];
        int i = si; // iterator for left part
        int j = mid + 1; // iterator for right part
        int k = 0; // iterator for temp arr
        int inversionCount = 0;
    
        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) { //comparison
                temp[k] = arr[i];
                i++; 
            } else {
                temp[k] = arr[j];
                j++; 
                inversionCount += (mid - i + 1);  // Count inversions
            }
            k++;
        }

        // Copy remaining elements from the left half
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining elements from the right half
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // copy temp to original arr
        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }

        return inversionCount;
    }

    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        int inversionCount = mergeSort(arr, 0, arr.length - 1);
        printArr(arr);
        System.out.println("InversionCount: "+inversionCount);
    }
} 