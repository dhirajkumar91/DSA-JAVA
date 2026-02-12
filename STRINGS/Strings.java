import java.util.Scanner;

@SuppressWarnings("unused")
public class Strings {
    //to print all the letters of the string
    public static void printLetters(String str) {
        for(int i=0; i<str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // char arr[] = {'a', 'b', 'c', 'd'};
        // String str = "abcd";
        // String str2 = new String("xyz");

        // //Strings are IMMUTABLE

        // // to take string as input
        // @SuppressWarnings("resource")
        // Scanner sc = new Scanner(System.in);
        // String name;
        // name = sc.nextLine(); //sc.nextLine() puri ki puri string print karwa dega, sc.next() kewal ek hi word leta hai
        // System.out.println(name);

        // To find the length of the string
        // String fullName = "Tony Stark";
        // System.out.println(fullName.length());

        //String concatenation
        String firstName = "Shradha";
        String lastName = "Khapra";
        String fullName = firstName + " " + lastName;
        // System.out.println(fullName);
        // System.out.println(fullName.charAt(0));

        printLetters(fullName);
    }
}
