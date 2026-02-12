import java.util.*;

public class basicStar {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        for(int line=1; line<=n; line++) {
            for(int star=1; star<=line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}