package DP;
// This also prints the parenthesis at which we get the minimum operation to multiply the matrix chain. 
import java.util.Arrays;

public class MCM2 {
    public static int mcm(int arr[], int i, int j, int dp[][]) {
        //base case
        if(i == j) {
            return 0;
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }

        int ans = Integer.MAX_VALUE;
        for(int k=i; k<j; k++) {
            int cost1 = mcm(arr, i, k, dp);
            int cost2 = mcm(arr, k+1, j, dp);
            int cost3 = arr[i-1]*arr[k]*arr[j];
            int finalCost = cost1+cost2+cost3;

            ans = Math.min(ans, finalCost);
        }

        return dp[i][j] = ans;
    }

    public static void printParenthesis(int i, int j, int[][] partition) {
        if (i == j) {
            System.out.print("A" + i);
            return;
        }
        System.out.print("(");
        printParenthesis(i, partition[i][j], partition); // left part
        printParenthesis(partition[i][j] + 1, j, partition); // right part
        System.out.print(")");
    }

    public static int mcmTab(int arr[]) {
        int n = arr.length;
        int dp[][] = new int[n][n];
        int partition[][] = new int[n][n];

        for(int i=0; i<n; i++) {
            dp[i][i] = 0;
        }
  
        for(int d=2; d<=n-1; d++) {
            for(int i=1; i<=n-d; i++) {
                int j=i+d-1;
                int ans = Integer.MAX_VALUE;
                for(int k=i; k<j; k++) {
                    int cost1 = dp[i][k];
                    int cost2 = dp[k+1][j];
                    int cost3 = arr[i-1]*arr[k]*arr[j];
                    int finalCost = cost1+cost2+cost3;

                    if(finalCost < ans) {
                        ans = finalCost;
                        partition[i][j] = k;
                    }
                }

                dp[i][j] = ans;
            }
        }

        print(dp);
        print(partition);

        System.out.print("Parenthesis = ");
        printParenthesis(1, n-1, partition);
        System.out.println();
        return dp[1][n-1];
    }

    public static void print(int dp[][]) {
        for(int i=0; i<dp.length; i++) {
            for(int j=0; j<dp[0].length; j++) {
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {30, 35, 15, 5, 10, 20, 25};
        int n = arr.length;
        int dp[][] = new int[n][n];
        for(int i=0; i<n; i++) {
            Arrays.fill(dp[i], -1);
        }

        // System.out.println("Minimum operation required = " + mcm(arr, 1, n-1, dp));
        // print(dp);

        System.out.println("Maximum value is: " + mcmTab(arr));
    }
}
