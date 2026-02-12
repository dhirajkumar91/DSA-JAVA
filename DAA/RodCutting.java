package DAA;

public class RodCutting {
    public static int rodCutting(int length[], int prices[], int C) { 
        int n = prices.length;
        int dp[][] = new int[n+1][C+1];

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<C+1; j++) {
                if(length[i-1] <= j) {
                    dp[i][j] = Math.max(dp[i-1][j], prices[i-1]+dp[i][j-length[i-1]]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        //to print which prices are selected
        int W = C;
        System.out.print("Selected prices are: ");
        for(int i=n; i>0 && W>0; i--) {
            if(dp[i][W] != dp[i-1][W]) {
                System.out.print(prices[i-1]+",");
                W = W-length[i-1];
            }
        }
        System.out.println();

        return dp[n][C];

    }
    public static void main(String[] args) {
        int length[] = {1, 2, 3, 4, 5, 6, 7, 8};
        int prices[] = {1, 5, 8, 9, 10, 17, 17, 20};
        int rodLength = 8;
        
        System.out.println(rodCutting(length, prices, rodLength));
    }
}
