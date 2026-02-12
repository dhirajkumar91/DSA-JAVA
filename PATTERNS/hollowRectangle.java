import java.util.Scanner;

public class hollowRectangle {

    public static void hollow_rectangle(int totRows, int totCols) {
        //outer loop
        for(int i=1; i<=totRows; i++) {
            //inner -> columns
            for(int j=1; j<=totCols; j++) {
                //cell -> (i,j)
                if(i == 1 || i == totRows || j == 1 || j == totCols) {
                    //boundry cells
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number of rows : ");
        int totRows = sc.nextInt();
        System.out.print("enter the number of columns : ");
        int totCols = sc.nextInt();

        hollow_rectangle(totRows, totCols);
    }
}
