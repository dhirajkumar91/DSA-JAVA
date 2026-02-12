package DP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Leetcode: 120
public class TriangleMinPathSum {
    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        Integer dp[][] = new Integer[n][n];
        return dfs(0, 0, triangle, dp);
    }

    public static int dfs(int i, int j, List<List<Integer>> triangle, Integer dp[][]) {
        int n = triangle.size();

        //Base case: last row
        if(i == n-1) {
            return triangle.get(i).get(j);
        }

        if(dp[i][j] != null) {
            return dp[i][j];
        }

        int downLeft = dfs(i+1, j, triangle, dp);
        int downRight = dfs(i+1, j+1, triangle, dp);

        dp[i][j] = triangle.get(i).get(j) + Math.min(downLeft, downRight);
        return dp[i][j];
    }

    public static int minTotalTab(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[][] = new int[n][n];

        //Base case: last row
        for(int j=0; j<n; j++) {
            dp[n-1][j] = triangle.get(n-1).get(j);
        }

        for(int i=n-2; i>=0; i--) {
            for(int j=0; j<=i; j++) {
                dp[i][j] = triangle.get(i).get(j) + Math.min(dp[i+1][j], dp[i+1][j+1]);
            }
        }

        return dp[0][0];
    }
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        List<List<Integer>> triangle = new ArrayList<>();
        triangle.add(Arrays.asList(2));
        triangle.add(Arrays.asList(3, 4));
        triangle.add(Arrays.asList(6, 5, 7));
        triangle.add(Arrays.asList(4, 1, 8, 3));

        TriangleMinPathSum sol = new TriangleMinPathSum();
        int result = sol.minimumTotal(triangle);
        System.out.println("Minimum path sum = " + result);

        System.out.println("Tabulation: " + minTotalTab(triangle));
    }
}
