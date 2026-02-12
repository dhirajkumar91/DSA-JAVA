import java.util.Scanner;

public class invertAndRotatedHalfPyra {

    public static void rotated_halfPyramid(int rows, int cols) {
        for(int i=1; i<=rows; i++) {
            //spaces
            for(int j=1; j<=rows-i; j++) {
                System.out.print(" ");
            }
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
        int rows = sc.nextInt();
        System.out.print("enter the number of columns : ");
        int Cols = sc.nextInt();

        rotated_halfPyramid(rows, Cols);
    }
}