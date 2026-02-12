package DP;
//This is HARD level problem.
public class WildCardMatching {
    // O(n*m)
    public static boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        boolean dp[][] = new boolean[n+1][m+1];

        //initialize
        dp[0][0] = true;
        //pattern = " "
        for(int i=1; i<n+1; i++) {
            dp[i][0] = false;
        }
        //s = " "
        for(int j=1; j<m+1; j++) {
            if(p.charAt(j-1) == '*') { //if pattern ka last char * hai to
                dp[0][j] = dp[0][j-1]; //agar true dega to true store hoga aur agar false dega to false store hoga
            } //baaki saare cases('?' or any other char) mein by default false store rahega
        }

        //bottom up
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                //case -> ith char == jth char || jth char == '?'
                if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?') {
                    dp[i][j] = dp[i-1][j-1];
                } else if(p.charAt(j-1) == '*') { //dp[i-1][j] means string ke last char ko pattern mein daal denge
                    dp[i][j] = dp[i-1][j] || dp[i][j-1]; //dp[i][j-1] means '*' ko ignore kiye hain
                } else {
                    dp[i][j] = false;
                }
            }
        }

        return dp[n][m];
    }
    public static void main(String[] args) {
        String s = "baaabab";
        String p = "*****ba*****ab";
        System.out.println(isMatch(s, p));
    }
}
