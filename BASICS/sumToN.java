import java.util.Scanner;

public class sumToN {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        int sum = 0;

        int i=1;
        while(i <= n) {
            sum += i;
            i++;
        }
        System.out.println("Sum of the numbers between 1 to " + n + " is " + sum);
    }
}
