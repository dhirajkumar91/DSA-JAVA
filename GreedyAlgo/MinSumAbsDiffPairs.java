package GreedyAlgo;

import java.util.Arrays;

//to find minimum sum of absolute differences of the pairs of elements from A and B
public class MinSumAbsDiffPairs {
    public static void main(String[] args) { //O(nlogn)
        int A[] = {4, 1, 8, 7};
        int B[] = {2, 3, 6, 5};

        Arrays.sort(A); //Arrays.sort() takes O(nlogn) time to sort the array
        Arrays.sort(B);

        int minDiff = 0;

        for(int i=0; i<A.length; i++) {
            minDiff += Math.abs(A[i] - B[i]);
        }

        System.out.println("min absolute diff of pairs = " + minDiff);
    }
}
