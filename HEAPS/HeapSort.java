package HEAPS;
//The logic here is for maxHeap to sort in ascending order.
//Reverse the logic of heapify to get the sorted elements in descending order.
public class HeapSort {
    public static void heapify(int arr[], int i, int size) {
        int left = 2*i+1;
        int right = 2*i+2;
        int maxIdx = i;

        if(left < size && arr[left] > arr[maxIdx]) {
            maxIdx = left;
        }

        if(right < size && arr[right] > arr[maxIdx]) {
            maxIdx = right;
        }

        if(maxIdx != i) {
            //swap
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;

            heapify(arr, maxIdx, size);
        }
    }

    public static void heapSort(int arr[]) { //total t.c = O(nlogn)
        //step1 - build maxHeap
        int n = arr.length;
        for(int i=n/2; i>=0; i--) { //i->index, n->size of heap, here size of heap is passed because size will change at every steps.
            heapify(arr, i, n); //O(n/2*logn) = O(nlogn)
        }

        //step2 - push largest element at end
        for(int i=n-1; i>0; i--) {
            //swap(first with last element)
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, 0, i); //O(nlogn)
        }
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 5, 3};
        heapSort(arr);

        //print
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
