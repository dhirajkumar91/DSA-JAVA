package DAA;

import java.util.Arrays;

public class FKnap2 {
    public static class Info {
        int val;
        int wt;
        double ratio;

        public Info(int v, int w) {
            this.val = v;
            this.wt = w;
            ratio = (double)v/w;
        }
    }

    public static double fractionalKnapsack(int val[], int wt[], int W) {
        int n = val.length;
        Info items[] = new Info[n];

        for(int i=0; i<n; i++) {
            items[i] = new Info(val[i], wt[i]);
        }

        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));
        double finalVal = 0.0;

        for(int i=0; i<n; i++) {
            if(W >= items[i].wt) {
                finalVal += items[i].val;
                W -= items[i].wt;
            } else {
                finalVal += W*items[i].ratio;
                break;
            }
        }

        return finalVal;
    }

    public static void main(String[] args) {
        int val[] = {60, 100, 120};
        int wt[] = {10, 20, 30};
        int W = 60;

        System.out.println("Final value is: " + fractionalKnapsack(val, wt, W));
    }
}
