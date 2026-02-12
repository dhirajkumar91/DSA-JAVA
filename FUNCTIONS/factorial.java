import java.util.Scanner;

public class factorial {

    public static int fact(int n) {
        int f = 1;

        for(int i=1; i<=n; i++) {
            f = f * i;
        }
        return f; //factorial of n
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("enter any samll number: ");
        int n = sc.nextInt();
        int factorial = fact(n);
        System.out.println("Factorial of "+ n + " is "+ factorial);
    }
}
