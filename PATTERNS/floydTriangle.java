import java.util.Scanner;

public class floydTriangle {

    public static void floydTri(int n) {
        //outer 
        int counter = 1;
        for(int i=1; i<=n; i++) {
            //inner - how many times will counter be printed
            for(int j=1; j<=i; j++) {
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number rows : ");
        int n = sc.nextInt();

        floydTri(n);
    }
}
