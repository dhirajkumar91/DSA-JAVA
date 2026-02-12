package RECURSION;
//We are given a string S, we need to find the count of all contiguous substrings starting and ending with the same character.
public class CountSubStrings {
    public static int countSubStrs(String str, int i, int j, int n) {
        if(n<=0 || n==1) {
            return n;
        }

        int res = countSubStrs(str, i+1, j, n-1) + countSubStrs(str, i, j-1, n-1) - countSubStrs(str, i+1, j-1, n-2);

        if(str.charAt(i) == str.charAt(j)) {
            res++;
        }

        return res;
    }
    public static void main(String[] args) {
        String str = "abcab";
        int n = str.length();
        System.out.println(countSubStrs(str, 0, n-1, n));
    }
}
