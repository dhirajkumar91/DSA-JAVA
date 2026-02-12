// Swap two numbers without using 3rd variable
public class Swap2 {
    public static void Swap(int a, int b) {
        // using binary XOR
        a = a ^ b;
        b = a ^ b; // b = (a^b)^b = a
        a = a ^ b; // a = (a^b)^a = b

        // using arithmatic operator
        // a = a + b;
        // b = a - b;
        // a = a - b;

        System.out.println("After swapping : ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 4;

        Swap(a, b);
    }
}
