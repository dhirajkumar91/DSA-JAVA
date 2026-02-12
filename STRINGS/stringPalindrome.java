public class stringPalindrome {

    // public static boolean isPalindrome(String str) {
    //     for(int i=0; i<str.length()/2; i++) {
    //         int n = str.length();
    //         if(str.charAt(i) != str.charAt(n-1-i)) {
    //             //not a palindrome
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    public static boolean isPalindrome(String str) {
        str = str.toLowerCase();
        int i=0, j=str.length()-1;
        while(i < j) {
            if(str.charAt(i) == str.charAt(j)) {
                return true;
            }
            i++;
            j--;
        }

        return false;
    }
    public static void main(String[] args) {
        String str = "racecar";

        System.out.println(isPalindrome(str));
    }
}
