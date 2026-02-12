package DivideAndConquer;
//Apply Merge sort to sort an array of Strings.(Easy)
// public class StringSorting {
//     public static void printArr(String arr[]) {
//         for(int i=0; i<arr.length; i++) {
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }

//     public static void mergeSortString(String arr[], int si, int ei) {
//         //base case
//         if (si >= ei) {
//             return;
//         }

//         //kaam
//         int mid = si + (ei-si)/2;
//         mergeSortString(arr, si, mid); //for left part
//         mergeSortString(arr, mid+1, ei); //for right part
//         merge(arr, si, mid, ei);
//     }

//     public static void merge(String arr[], int si, int mid, int ei) {
//         String temp[] = new String[ei-si+1];
//         int i = si;
//         int j = mid+1;
//         int k = 0; // iterator for temp arr

//         while(i <= mid && j <= ei) {
//             if(arr[i].compareTo(arr[j]) < 0) {
//                 temp[k] = arr[i];
//                 i++;
//             } else {
//                 temp[k] = arr[j];
//                 j++;
//             }
//             k++;
//         }

//         // Copy remaining elements from the right half
//         while(i <= mid) {
//             temp[k++] = arr[i++];
//         }

//         // Copy remaining elements from the right half
//         while(j <= ei) {
//             temp[k++] = arr[j++];
//         }

//         // copy tmep to original array
//         for(k=0, i=si; k<temp.length; k++, i++) {
//             arr[i] = temp[k];
//         }
//     }
//     public static void main(String[] args) {
//         String arr[] = {"sun", "earth", "mars", "mercury"};
//         System.out.println("Original array: ");
//         printArr(arr);
//         mergeSortString(arr, 0, arr.length-1);
//         System.out.println("Sorted array: ");
//         printArr(arr);
//     }
// }


// solution with function type String
public class StringSorting {
    
    // Function to print the array
    public static void printArr(String arr[]) {
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    // Merge Sort function that returns a sorted string
    public static String mergeSortString(String arr[], int si, int ei) {
        // Base case: If only one element, return the element itself
        if (si == ei) {
            return arr[si];
        }

        // Find the middle index
        int mid = si + (ei - si) / 2;

        // Recursively sort left and right halves
        String leftSorted = mergeSortString(arr, si, mid);
        String rightSorted = mergeSortString(arr, mid + 1, ei);

        // Merge the sorted halves and return as a string
        return merge(leftSorted.split(" "), rightSorted.split(" "));
    }

    // Merge function to combine two sorted halves and return a single sorted string
    public static String merge(String left[], String right[]) {
        StringBuilder sortedString = new StringBuilder();
        int i = 0, j = 0;

        // Compare and merge elements
        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) < 0) {
                sortedString.append(left[i++]).append(" ");
            } else {
                sortedString.append(right[j++]).append(" ");
            }
        }

        // Copy remaining elements from left half
        while (i < left.length) {
            sortedString.append(left[i++]).append(" ");
        }

        // Copy remaining elements from right half
        while (j < right.length) {
            sortedString.append(right[j++]).append(" ");
        }

        return sortedString.toString().trim();
    }

    public static void main(String[] args) {
        String arr[] = {"sun", "earth", "mars", "mercury"};

        System.out.println("Original Array:");
        printArr(arr);

        String sortedString = mergeSortString(arr, 0, arr.length - 1);

        System.out.println("Sorted String: " + sortedString);
    }
}