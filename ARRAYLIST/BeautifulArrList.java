package ARRAYLIST;

import java.util.ArrayList;

public class BeautifulArrList {
    //iterative approach
    public static ArrayList<Integer> beautifulArr(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1); //start with base case: [1]

        for(int i=2; i<=n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();

            //Step 1: Generate evnen numbers from the current sequence
            for(Integer e : ans) {
                if(2*e <= n) {
                    temp.add(e * 2);
                }
            }

            //Step 2: Generate odd numbers from the current sequence
            for(Integer e : ans) {
                if(2 * e -1 <= n) {
                    temp.add(2 * e -1);
                }
            }
            ans = temp;  //update ans with the new sequence
        }
        return ans;
    }


    //Divide & Conquer
//     public static ArrayList<Integer> beautifulArr(int n) {
//         ArrayList<Integer> res = new ArrayList<>();
//         divideConquer(1, 1, res, n);
//         return res;
//     }

//     public static void divideConquer(int start, int increment, ArrayList<Integer> res, int n) {
//         if(start + increment > n) {
//             res.add(start);
//             return;
//         }
//         divideConquer(start, 2*increment, res, n);
//         divideConquer(start+increment, 2*increment, res, n);
//     }


    public static void main(String[] args) {
        int n = 4;

        System.out.println(beautifulArr(n));
    }
}