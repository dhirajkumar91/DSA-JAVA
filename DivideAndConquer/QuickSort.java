package DivideAndConquer;

public class QuickSort {
    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void quickSort(int arr[], int si, int ei) {
        if(si >= ei) {
            return;
        }
        //pivot element --> last element
        int pIdx = partition(arr, si, ei); //pIdx --> partition index
        quickSort(arr, si, pIdx-1); //left
        quickSort(arr, pIdx+1, ei); //right
    }

    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si-1; //to make place for els smaller than pivot(actually initializing with -1)

        for(int j=si; j<ei; j++) {
            if(arr[j] <= pivot) {
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        //pivot ko sahi jagah par laane ke liye ek baar fir se swaping karna padega
        i++;
        //swap
        int temp = pivot;
        arr[ei] = arr[i]; // here pivot = arr[i] nahi likhna hai kyoki pivot ek variable aur hamein index par array ke andar change karna hai
        arr[i] = temp;
        return i;
    }
    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 8, 2, 5};
        quickSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
