package DP;
//Leetcode 1048 : Longest String Chain
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestStringChain {
    //Recursion
    public static int lscRec(String words[]) {
        HashSet<String> wordSet = new HashSet<>(Arrays.asList(words));
        int maxChain = 1;

        for(String word : words) {
            maxChain = Math.max(maxChain, dfs(word, wordSet));
        }

        return maxChain;
    }
    public static int dfs(String word, HashSet<String> wordSet) {
        int best = 1;
        for(int i=0; i<word.length(); i++) {
            StringBuilder sb = new StringBuilder(word);
            sb.deleteCharAt(i);
            String prev = sb.toString();

            if(wordSet.contains(prev)) {
                best = Math.max(best, dfs(prev, wordSet) + 1);
            }
        }

        return best;
    }

    //Tabulation
    public static int lscTab(String words[]) {
        //if we write {Arrays.sort(words);} this will sorts lexicographically(dictionary order).
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        Map<String, Integer> dp = new HashMap<>();
        int maxChain = 1;

        for(String word : words) {
            int best = 1;
            for(int i=0; i<word.length(); i++) {
                StringBuilder sb = new StringBuilder(word);
                sb.deleteCharAt(i);
                String prev = sb.toString();

                if(dp.containsKey(prev)) {
                    best = Math.max(best, dp.get(prev) + 1);
                }
            }

            dp.put(word, best);
            maxChain = Math.max(maxChain, best);
        }

        return maxChain;
    }

    //Memoization
    private Map<String, Integer> memo = new HashMap<>();
    private Set<String> wordSet;

    public int longestStrChain(String[] words) {
        // Store all words in a set for O(1) lookup
        wordSet = new HashSet<>(Arrays.asList(words));
        int maxChain = 1;

        // Try starting DFS from every word
        for (String word : words) {
            maxChain = Math.max(maxChain, dfs(word));
        }
        return maxChain;
    }

    // DFS with memoization
    private int dfs(String word) {
        if (memo.containsKey(word)) {
            return memo.get(word);
        }

        int best = 1; // At least this word itself

        // Try deleting one character to form predecessor
        for (int i = 0; i < word.length(); i++) {
            StringBuilder sb = new StringBuilder(word);
            sb.deleteCharAt(i);
            String prev = sb.toString();

            if (wordSet.contains(prev)) {
                best = Math.max(best, 1 + dfs(prev));
            }
        }

        memo.put(word, best);
        return best;
    }

    public static void main(String[] args) {
        String words[] = {"xbc","pcxbcf","xb","cxbc","pcxbc"};
        LongestStringChain solver = new LongestStringChain();
        System.out.println(solver.lscTab(words));
        System.out.println(lscRec(words));
        System.out.println(solver.longestStrChain(words));
    }
}
