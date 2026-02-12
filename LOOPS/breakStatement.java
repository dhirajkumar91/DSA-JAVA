import java.util.*;
public class breakStatement {
    public static void main (String args[]) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        
        do {
            System.out.print("enter your number : ");
            int n = sc.nextInt();
            
            if(n % 10 == 0) {
                break;
            }
            System.out.println(n);
        } while(true);
    }
}
