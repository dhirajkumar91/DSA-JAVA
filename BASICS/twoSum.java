//method 1
// public class twoSum {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 5;
//         int sum = a + b;
//         System.out.println(sum);
//     }
// }

//method 2

import java.util.*;

public class twoSum {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in); 
        int a = sc.nextInt();
        int b = sc.nextInt();
        //sum
        // int sum = a + b;
        //product
        int product = a * b;
        System.out.println(product);
    }
}
