package RECURSION;
// To calculate the sum of first n natural numbers
public class SumToN {
    public static int calcSum(int n) {
        int sum = 0;
        if(n == 1) { // base case
            return 1;
        }
        sum = n + calcSum(n-1);
        return sum;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(calcSum(n));
    }
}
