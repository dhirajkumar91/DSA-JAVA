package RECURSION;

// public class XtoPowerN {
//     public static int power(int x, int n) {
//         if(n == 0) {
//             return 1;
//         }
//         // int xnm1 = power(x, n-1);
//         // int xn = x * xnm1;
//         // return xn;
//         // or
//         return x * power(x, n-1); // T.C = O(n)
//     }
//     public static void main(String[] args) {
//         System.out.println(power(2, 4));
//     }
// }


// More optimized code with better time complexity
// T.C = O(logn)
public class XtoPowerN {
    public static int optimizedPower(int a, int n) {
        if(n == 0) {
            return 1;
        }
        int halfPower = optimizedPower(a, n/2);
        int halfPowerSq = halfPower * halfPower; // ex. a^8 = a^4*a^4
        // if n is odd
        if(n % 2 != 0) {
            halfPowerSq = a * halfPowerSq;
        }

        return halfPowerSq;
    }
    public static void main(String[] args) {
        int a = 2;
        int n = 10;
        System.out.println(optimizedPower(a, n));
    }
}