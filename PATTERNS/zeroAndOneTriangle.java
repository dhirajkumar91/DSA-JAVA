import java.util.Scanner;

public class zeroAndOneTriangle {

    public static void zeroAndOne_triangle(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                if((i+j)%2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number rows : ");
        int n = sc.nextInt();

        zeroAndOne_triangle(n);
    }
}
