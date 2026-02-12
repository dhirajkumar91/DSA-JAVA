package DAA;

import java.util.Arrays;

public class FractionalKnapsack {
    public static void main(String[] args) {
        int val[] = {60, 100, 120};
        int wt[] = {10, 20, 30};
        int W = 60;

        double ratio[][] = new double[val.length][2];

        for(int i=0; i<val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = (double)val[i]/wt[i];
        }

        Arrays.sort(ratio, (a, b) -> Double.compare(b[1], a[1]));
        double finalVal = 0.0;
        for(int i=0; i<val.length; i++) {
            int idx = (int)ratio[i][0];
            if(W >= wt[idx]) {
                finalVal += val[idx];
                W -= wt[idx];
            } else {
                finalVal += (ratio[i][1] * W);
                break;
            }
        }

        System.out.println("final value = " + finalVal);
    }
}
