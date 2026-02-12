package HEAPS;
// To insert data in a heap.
// The logic used is for minHeap
import java.util.ArrayList;

// Must revise this implementation for interviews.
public class InsertInHeap {
    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) {
            // add at last idx
            arr.add(data);

            int x = arr.size() - 1; // x is child index
            int par = (x - 1) / 2; // parent index

            while (arr.get(x) < arr.get(par)) { // O(logn) because we are going towards parent and maxm we can go upto
                                                // the level of the tree(for n nodes there are logn levels)
                // swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }
        }

        // to get the minimum element in heap
        public int peek() {
            return arr.get(0); // because in min heap, root is the minimum element
        }

        private void heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minIdx = i; // we always assume the minimum element is root

            if(left < arr.size() && arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }

            if(right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            if(minIdx != i) { //minIdx == i means jab hamne node ko delete kiya fir bhi heap balanced raha
                //swap
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx); //it will again and again fix the heap until the heap is finally fixed
            }
        }

        // to delete elments from heap(here, we are deleting the element which we are
        // peeking(i.e. 0th element))
        public int remove() {
            int data = arr.get(0); // we will delete the 0th element

            // step1 - swap first & last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));
            arr.set(arr.size() - 1, temp);

            // step2 - delete last
            arr.remove(arr.size() - 1);

            // step3 - heapify
            heapify(0); //calling heapify for root

            return data;
        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }
    }

    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);
        h.add(2);

        while(!h.isEmpty()) {
            System.out.println(h.peek());
            h.remove();
        }
    }
}
