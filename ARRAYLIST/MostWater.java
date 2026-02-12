package ARRAYLIST;

import java.util.ArrayList;

public class MostWater {
    //brute force - O(n^2)
    // public static int storeWater(ArrayList<Integer> height) {
    //     int maxWater = 0;

    //     for(int i=0; i<height.size(); i++) {
    //         for(int j=i+1; j<height.size(); j++) { //ek ek kar ke heights ka pair nikalenge
    //             int ht = Math.min(height.get(i), height.get(j)); //heights ke pair mein jo min ht hoga utna hi water store hoga
    //             int width = j-i; //ht ke pairs ke bich ka distance = width
    //             int currWater = ht * width; //ek ek kar ke saare pairs ka water area calculate karenge
    //             maxWater = Math.max(maxWater, currWater); //sab pairs ko mila ke jo max area dega wahi max stored water hoga 
    //         }
    //     }

    //     return maxWater;
    // }

    //2 pointer approach - O(n)
    public static int storeWater(ArrayList<Integer> height) {
        int maxWater = 0;
        int lp = 0; //lp = left pointer
        int rp = height.size()-1; //rp = right pointer

        while (lp < rp) {
            //calculate water area
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp-lp;
            int currWater = ht * width;
            maxWater = Math.max(maxWater, currWater);

            //update pointer
            if(height.get(lp) < height.get(rp)) {
                lp++;
            } else {
                rp--;
            }
        }

        return maxWater;
    }
    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        //1, 8, 6, 2, 5, 4, 8, 3, 7
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(storeWater(height));
    }
}
