package DAA;

public class ZeroOneKnapsack {
    public static int knapsack(int wt[], int val[], int W) {
        int n = wt.length;
        int dp[][] = new int[n+1][W+1];
        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;
        }
        for(int j=0; j<W+1; j++) {
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++) {
                if(wt[i-1] <= j) {
                    //include
                    int ans1 = val[i-1] + dp[i-1][j-wt[i-1]];
                    //exclude
                    int ans2 = dp[i-1][j];
                    dp[i][j] = Math.max(ans1, ans2);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        int w = W;
        for(int i=n; i>0 && w>0; i--) {
            if(dp[i][w] != dp[i-1][w]) {
                System.out.print("(" + wt[i-1] + "," + val[i-1] + ")");
                w = w-wt[i-1];
            }
        }
        System.out.println();

        return dp[n][W];
    }

    public static void main(String[] args) {
        int wt[] = {1, 3, 4, 5};
        int val[] = {1, 4, 5, 7};
        int W = 7;
        System.out.println("maximum value is : " + knapsack(wt, val, W));
    }
}
