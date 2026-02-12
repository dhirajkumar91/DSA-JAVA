package DP;

import java.util.Arrays;

public class ClimbingStairs {
    //recursive code
    // public static int countWays(int n) { // O(2^n)
    //     if(n == 0) {
    //         return 1;
    //     }
    //     if(n < 0) {
    //         return 0;
    //     }
    //     return countWays(n-1) + countWays(n-2);
    // }

    // memoization -> using an extra space using array ways[]
    public static int countWays(int n, int ways[]) { // O(n)
        if(n == 0) {
            return 1;
        }
        if(n < 0) {
            return 0;
        }

        if(ways[n] != -1) { // agar kisi n ke liye call laga hai aur wo pahle hi calculate hoke ways[] mein save ho chuka hai to return ho jayega
            return ways[n]; 
        }

        ways[n] = countWays(n-1, ways) + countWays(n-2, ways);
        return ways[n];
    }

    // tabulation O(n)
    public static int countWaysTab(int n) {
        int dp[] = new int[n+1];
        dp[0] = 1; // initialization

        //tabulation loop
        for(int i=1; i<=n; i++) {
            if(i == 1) {
                dp[i] = dp[i-1] + 0;
            } else {
                dp[i] = dp[i-1] + dp[i-2];
            }
        }

        return dp[n];
    }
    public static void main(String[] args) {
        int n = 5;
        //System.out.println(countWays(n));

        //memoization
        int ways[] = new int[n+1];
        Arrays.fill(ways, -1);
        System.out.println(countWays(n, ways));
        System.out.println(countWaysTab(n));
    }
}
