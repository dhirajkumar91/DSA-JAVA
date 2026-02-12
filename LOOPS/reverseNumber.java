//import java.util.*;

public class reverseNumber {
    public static void main(String args[]) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter n : ");
        // int n = sc.nextInt();
        // int reverse = 0;
        // for(n=n; n>0; n/=10) {
        //     reverse = reverse*10 + n%10;
        // }
        // System.out.println(reverse);

        //while loop
        int n = 10899;
        int rev = 0;

        while(n > 0) {
            int lastDigit = n % 10;
            rev = (rev*10) + lastDigit;
            n = n/10;
        }
        System.out.println(rev);
    }
}
