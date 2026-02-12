package GreedyAlgo;
//this works for when the activities are soreted on the basis of their end times
import java.util.ArrayList;

// We are given n activities with their start and end times. Select the maximum number of activities that 
// can be performed by a single person, assuming that a person can only work on a single activity at a time.
public class ActivitySelection {
    public static void main(String[] args) { //T.C. O(n)
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};

        //it is given that the activities are sorted on the basis of their end times
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        //always choose the 1st activity in start
        maxAct = 1;
        ans.add(0);
        int lastEnd = end[0];
        for(int i=0; i<end.length; i++) {
            if(start[i] >= lastEnd) {
                //selecting new activity
                maxAct++;
                ans.add(i);
                lastEnd = end[i];
            }
        }
        System.out.println("max activities = " + maxAct);
        for(int i=0; i<ans.size(); i++) {
            System.out.print("A"+ans.get(i)+" ");
        }
        System.out.println();
    }
}
