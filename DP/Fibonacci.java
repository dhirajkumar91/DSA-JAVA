package DP;
// Fibonacci using Memoization.
public class Fibonacci {
    // public static int fib(int n, int f[]) {
    //     if(n == 0 || n == 1) {
    //         return n;
    //     }
    //     if(f[n] != 0) { //fib(n) is already calculated then return that value there is no need to calculate the same thing again
    //         return f[n];
    //     }
    //     f[n] = fib(n-1, f) + fib(n-2, f);
    //     return f[n];
    // }

    // if we initialize the array using for loop in main
    public static int fib(int n, int f[]) {
        if(n == 0 || n == 1) {
            f[n] = n;
            return f[n];
        }

        if(f[n] != -1) {
            return f[n];
        }

        f[n] = fib(n-1, f) + fib(n-2, f);
        return f[n];
    }

    public static void fibTab(int n) {
        int dp[] = new int[n+1];
        //initialization
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        
        //printing the series
        for(int i=0; i<=n; i++) {
            System.out.print(dp[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int n = 5;
        int f[] = new int[n+1]; 
        //System.out.println(fib(n, f)); // ans = 5

        // fib(n, f); // fill the array
        // //fill the base cases manually
        // f[0] = 0;
        // if(n > 0) {
        //     f[1] = 1;
        // }

        for(int i=0; i<=n; i++) {
            f[i] = -1;
        }

        fib(n, f);
        
        //print the sequence
        System.out.print("Fibonacci sequence up to " + n + ": ");
        for(int i=0; i<=n; i++) {
            System.out.print(f[i] + " ");
        }
        System.out.println();

        System.out.print("Fibonacci using tabulation: ");
        fibTab(n);
    }
}
