package STACK;

import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) { // O(n)
        int arr[] = {6, 8, 0, 1, 3};
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

        for(int i=arr.length-1; i>=0; i--) {
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]) { //stack ke elements agar chhote honge arr[i] se to pop karwana hai
                s.pop();
            }

            if(s.isEmpty()) { //agar stack pura khali ho jaye
                nxtGreater[i] = -1;
            } else {
                nxtGreater[i] = arr[s.peek()];
            }       
            
            s.push(i); //element ke index ko push karna hai stack ke andar
        }

        for(int i=0; i<nxtGreater.length; i++) {
            System.out.print(nxtGreater[i]+" ");
        }
        System.out.println();

        //Questions based on this concept(these questions are eventually asked in interviews)
        //next Greater Right(we did)
        //next Greater Left
        //next Smaller Right
        //next Smaller Left
    }
}