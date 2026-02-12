package GreedyAlgo;
//Given an array of jobs where every job has a deadline and profit if the job is finished before the deadline. 
//It is also given that every job takes a single unit of time, so the meinimum possible deasline for any job is 1.
//Maximize the total profit if only one job cab be scheduled at a time.


//Solve Leetcode: 1235

import java.util.ArrayList;
import java.util.Collections;

public class JobSequencing {

    public static class Job {
        int deadline;
        int profit;
        int id; //id means => if id=1 ->JobA, if id=2 -> JobB, if id=3 -> JobC

        public Job(int i, int d, int p) {
            id = i;
            deadline = d;
            profit = p;
        }
    }
    public static void main(String[] args) {
        int jobsInfo[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};

        ArrayList<Job> jobs = new ArrayList<>(); //converting jobsInfo to jobs object

        for(int i=0; i<jobsInfo.length; i++) {
            jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
        }

        //Sorting of objects
        // Collections.sort(jobs, (a,b) -> b.profit-a.profit); //it is sorted in descending order, to sort in ascending order a.profit-b.profit
        //or
        Collections.sort(jobs, (obj1, obj2) -> obj2.profit-obj1.profit); //descending order //it is the way to sort objects(remember)

        ArrayList<Integer> seq = new ArrayList<>();
        int time = 0;
        for(int i=0; i<jobs.size(); i++) {
            Job curr = jobs.get(i);
            if(curr.deadline > time) {
                seq.add(curr.id);
                time++;
            }
        }
        //print seq
        System.out.println("max jobs = " + seq.size());
        for(int i=0; i<seq.size(); i++) {
            System.out.print(seq.get(i) + " ");
        }
        System.out.println();
    }
}
