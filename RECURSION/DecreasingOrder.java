package RECURSION;
// Print numbers from n to 1(Decreasing Order)
public class DecreasingOrder {
    public static void printDecreasing(int n) {
        if(n == 1) { // base case
            System.out.print(n);
            return;
        }
        System.out.print(n+" ");
        printDecreasing(n-1);
    }
    public static void main(String[] args) {
        int n = 10;
        printDecreasing(n);
    }
}