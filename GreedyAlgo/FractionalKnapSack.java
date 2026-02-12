package GreedyAlgo;

import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapSack {
    public static void main(String[] args) {
        int val[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int W = 50; //maximum capacity of the knapsack

        //making 2D array to sort the ratios
        double ratio[][] = new double[val.length][2];
        //0th col => idx; 1st col => ratio

        for(int i=0; i<val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i]/(double)weight[i];
        }

        //sorting in ascending order
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        //sort the ratio in descending order then iterate from 0 to ratio.length-1
        //Arrays.sort(ratio, (a, b) -> Double.compare(b[1], a[1]));

        int capacity = W;
        double finalVal = 0.0;

        //we need the ratios to be sorted in descending order so we use reverse loop
        for(int i=ratio.length-1; i>=0; i--) {
            int idx = (int)ratio[i][0];
            if(capacity >= weight[idx]) {
                finalVal += val[idx]; //means full weight of the item is added
                capacity -= weight[idx];
            } else {
                //include fractional item
                finalVal += (ratio[i][1] * capacity);
                capacity = 0;
            }
        }
        System.out.println("final val = " + finalVal);
    }
}
