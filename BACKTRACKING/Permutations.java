package BACKTRACKING;
// find all permutations of the string
public class Permutations {
    public static void findPermutations(String str, String ans) {
        //base case
        if(str.length() == 0) {
            System.out.println(ans);
            return;
        }
        //Recursion
        for(int i=0; i<str.length(); i++) {
            char currChar = str.charAt(i);
            //removing the current character as:
            //"abcde" => "ab" + "de" = "abde"
            String newStr = str.substring(0, i) + str.substring(i+1);
            findPermutations(newStr, ans+currChar);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        findPermutations(str, "");
    }
}