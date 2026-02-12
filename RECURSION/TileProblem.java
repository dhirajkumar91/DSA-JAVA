package RECURSION;

public class TileProblem {
    public static int tilingProblem(int n) { // 2 x n (floor size)
        // base case 
        if(n == 0 || n == 1) {
            return 1;
        }
        // Vertical choice
        int fnm1 = tilingProblem(n-1);

        // horizontal choice
        int fnm2 = tilingProblem(n-2);

        int totWays = fnm1 + fnm2;
        return totWays;
    }
    public static void main(String[] args) {
        System.out.println(tilingProblem(4));
    }
} // same code we can use when we have the floor size of 4 x 1
