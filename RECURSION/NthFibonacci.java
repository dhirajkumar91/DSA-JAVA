package RECURSION;
// calculate nth term in fibonacci
public class NthFibonacci {
    public static int fib(int n) {
        if(n == 0 || n == 1) { // base case
            return n;
        }
        // int fibonacci = fib(n-1) + fib(n-2);
        // return fibonacci;
        // or
        int f1 = fib(n-1);
        int f2 = fib(n-2);
        return f1 + f2;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(fib(n));
    }
}
