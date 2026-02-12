package GreedyAlgo;
//if activities are not given on the basis of end times
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class ActivitySelection2 {
    public static void main(String[] args) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};

        //sorting
        int activities[][] = new int[start.length][3]; //2D array with 3 columns and rows equal to the number of activities
        //1st column contains index of the activities, 2nd col contains start time and 3rd col contains end time
        for(int i=0; i<start.length; i++) {
            activities[i][0] = i; //1st col contains index of the activities
            activities[i][1] = start[i]; //2nd col contains start time
            activities[i][2] = end[i]; // 3rd col contains end time
        }
        //to sort 2D array we use Comparators(Comparators aise functions hote hain jo define karte hain ki sorting honi kaise chahiye)
        //lambda function -> short form of a big form ->
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2])); //o->o[2] means sort the 3rd column elements i.e. on the basis of ending time

        //it is given that the activities are sorted on the basis of their end times
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        //always choose the 1st activity in start
        maxAct = 1;
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];
        for(int i=0; i<end.length; i++) {
            if(activities[i][1] >= lastEnd) {
                //selecting new activity
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }
        System.out.println("max activities = " + maxAct);
        for(int i=0; i<ans.size(); i++) {
            System.out.print("A"+ans.get(i)+" ");
        }
    }
}
