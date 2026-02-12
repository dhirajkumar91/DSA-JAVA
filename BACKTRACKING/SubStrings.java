package BACKTRACKING;

public class SubStrings {
    public static void findSubsets(String str, String ans, int i) {
        //base case
        if(i == str.length()) {
            if(ans.length() == 0) {
                System.out.println("null");
            }
            System.out.println(ans); //ans is the string which stores the substrings
            return;
        }

        //choices
        //yes
        findSubsets(str, ans+str.charAt(i), i+1); //substring ko ans mein add karwa dena hai
        //no
        findSubsets(str, ans, i+1); //ans ko khali chhod dena hai
    }
    public static void main(String[] args) {
        String str = "abc";
        findSubsets(str, "", 0);
    }
}