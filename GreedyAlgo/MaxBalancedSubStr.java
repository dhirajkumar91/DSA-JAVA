package GreedyAlgo;
// Maximum Balanced String Partitions: We have balanced string str of size N with an equal number of L and R,
//the task is to find a maximum number X, such that a given string can be partitioned into X balanced substring.
//A string is called to be balanced if the number of ‘L’s in the string equals the number of ‘R’s.
public class MaxBalancedSubStr {
    public static void main(String[] args) {
        String str = "LRRRRLLRLLRL";

        int lCount = 0, rCount = 0;
        int partitionCount = 0;

        for(int i=0; i<str.length(); i++) {
            if(str.charAt(i) == 'L') {
                lCount++;
            } else if(str.charAt(i) == 'R') {
                rCount++;
            }

            if(lCount == rCount) {
                partitionCount++;
                lCount = 0; //reset the value of lCount and rCount
                rCount = 0;
            }

        }

        System.out.println("total max partition possible = " + partitionCount);
    }
}
