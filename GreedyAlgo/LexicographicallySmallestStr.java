package GreedyAlgo;

public class LexicographicallySmallestStr {

    public static String getSmallestString(int N, int K) {
        char result[] = new char[N];

        //Initialize the array with 'a'
        for(int i=0; i<result.length; i++) {
            result[i] = 'a';
        }

        int remaining = K-N;
        int idx = N-1;

        //fill from the rightmost position
        while(remaining > 0) {
            int addValue = Math.min(25, remaining);
            result[idx] = (char)('a' + addValue); //setting the character
            remaining -= addValue;
            idx--; //move to the left
        }

        return new String(result);
    }
    public static void main(String[] args) {
        System.out.println(getSmallestString(5, 42));
        System.out.println(getSmallestString(3, 25));
    }
}
