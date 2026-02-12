import java.util.Scanner;

public class decimalToBinary {

public static void decToBin(int n) {
    int myNum = n;
    int pow = 0;
    int binNum = 0;

    while(n > 0) {
        int rem = n % 2;
        binNum = binNum + (rem * (int)Math.pow(10, pow));

        pow++;
        n = n/2;
    }
    System.out.print("Binary of " + myNum + " is " + binNum);
}
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("enter any decimal number : ");
        int n = sc.nextInt();

        decToBin(n);
    }
}
