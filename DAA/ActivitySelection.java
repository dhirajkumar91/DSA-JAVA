package DAA;

import java.util.*;

public class ActivitySelection {
    public static class Info {
        String name;
        int start;
        int finish;

        public Info(String a, int s, int f) {
            this.start = s;
            this.finish = f;
            this.name = a;
        }
    }

    public static int activitySel(String arr[], int start[], int finish[]) {
        int n = start.length;
        Info activity[] = new Info[n];

        for (int i = 0; i < n; i++) {
            activity[i] = new Info(arr[i], start[i], finish[i]);
        }

        Arrays.sort(activity, (a, b) -> a.finish - b.finish);

        int lastEnd = activity[0].finish;
        int count = 1;
        System.out.print(activity[0].name + " ");
        for(int i=1; i<n; i++) {
            if(activity[i].start>=lastEnd) {
                System.out.print(activity[i].name + " ");
                count++;
                lastEnd = activity[i].finish;
            }
        }
        System.out.println();
        return count;
    }

    public static void main(String[] args) {
        String arr[] = {"A0", "A1", "A2", "A3", "A4", "A5", "A6", "A7"};
        int start[] = {1, 0, 1, 4, 2, 5, 3, 4};
        int finish[] = {3, 4, 2, 6, 9, 8, 5, 5};
        System.out.println(activitySel(arr, start, finish));
    }
}
