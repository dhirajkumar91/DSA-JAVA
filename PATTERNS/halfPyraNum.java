import java.util.Scanner;

public class halfPyraNum {

    public static void rotated_halfPyramid(int rows) {
        for(int i=1; i<=rows; i++) {
            //printing numbers
            for(int j=1; j<=rows-i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number rows : ");
        int rows = sc.nextInt();
        // System.out.print("enter the number of columns : ");
        // int Cols = sc.nextInt();

        rotated_halfPyramid(rows);
    }
}
