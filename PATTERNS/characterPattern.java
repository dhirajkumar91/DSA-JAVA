import java.util.Scanner;

public class characterPattern {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        // char ch = 65; //or
        char ch = 'A';
        for(int line=1; line<=n; line++) {
            for(int character=1; character<=line; character++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
