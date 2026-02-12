import java.util.Scanner;

public class butterfly {

    public static void butter_fly(int n) {
        //1st half
        for(int i=1; i<=n; i++) {
            //stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            //spaces
            for(int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            //stars
            for(int k=1; k<=i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //2nd half
        for(int i=n; i>=1; i--) {
            //stars = i
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            //spaces
            for(int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            //stars = i
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number rows : ");
        int n = sc.nextInt();

        butter_fly(n);
    }
}
