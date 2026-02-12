/*
Binomial coefficient -> nCr = n!/r!(n-r)!
*/
import java.util.Scanner;

public class binomialCoefficient {

    public static int fact(int n) {
        int f = 1;

        for(int i=1; i<=n; i++) {
            f = f * i;
        }
        return f; //factorial of n
    }

    public static int binCoeff(int n, int r) {
        int fact_n = fact(n);
        int fact_r = fact(r);
        int fact_nmr = fact(n-r);

        int binCoeff = fact_n / (fact_r * fact_nmr);
        return binCoeff;
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Enter r: ");
        int r = sc.nextInt();
        int binomialCoefficient = binCoeff(n, r);
        System.out.println("Binomial coefficent is : "+ binomialCoefficient);
    }
}