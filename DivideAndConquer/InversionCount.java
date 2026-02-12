package DivideAndConquer;

public class InversionCount {
    // Brute Force O(n^2)
    // public static int getInvCount(int arr[]) {
    //     int n = arr.length;
    //     int invCount = 0;
    //     for(int i=0; i<n-1; i++) {
    //         for(int j=i+1; j<n; j++) {
    //             if(arr[i] > arr[j]) {
    //                 invCount++;
    //             }
    //         }
    //     }
    //     return invCount;
    // }

    // using merge sort
    public static int mergeSortAndCount(int arr[], int si, int ei) {
        if (si >= ei) {
            return 0;
        }

        int mid = si + (ei - si) / 2;
        int leftInversions = mergeSortAndCount(arr, si, mid);
        int rightInversions = mergeSortAndCount(arr, mid + 1, ei);
        int mergeInversions = mergeAndCount(arr, si, mid, ei);

        return leftInversions + rightInversions + mergeInversions;
    }

    public static int mergeAndCount(int arr[], int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];
        int i = si, j = mid + 1, k = 0;
        int inversionCount = 0;

        while (i <= mid && j <= ei) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                inversionCount += (mid - i + 1);  // Count inversions
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }

        return inversionCount;
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 1, 3, 5};
        // System.out.println("Inversion count: "+getInvCount(arr));

        int n = arr.length;

        int inversionCount = mergeSortAndCount(arr, 0, n - 1);

        System.out.println("Total Inversions: " + inversionCount);
    }
}