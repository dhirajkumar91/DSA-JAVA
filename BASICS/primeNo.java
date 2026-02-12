// import java.util.Scanner;

// public class primeNo {
//     public static void main(String[] args) {
//         @SuppressWarnings("resource")
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         if(n==2) {
//             System.out.println("n is prime");
//         } else {
//             boolean isPrime = true;
//             //for(int i=2; i<=n-1; i++) { //or
//             for(int i=2; i<=Math.sqrt(n); i++) {
//                 if(n % i == 0) { // n is a multiple of i(i not equal to 1 or n)
//                     isPrime = false;
//                 }
//             }

//             if(isPrime == true) {
//                 System.out.println("n is prime");
//             } else {
//                 System.out.println("n is not prime");
//             }   
//         }
//     }
// }

import java.util.*;

public class primeNo {

    // public static boolean isPrime(int n) {
    //     for(int i=2; i<=n-1; i++) {
    //         if(n % i == 0) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    //Other more optimized method
    public static boolean isPrime(int n) {
        if(n == 2) {
            return true;
        }
        for(int i=2; i<=Math.sqrt(n); i++) {
            if(n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of n : ");
        int n = sc.nextInt();
        System.out.println(isPrime(n));
    }
}