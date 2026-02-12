package STACK;

import java.util.Stack;

public class StockSpan {
    public static void stockSpan(int stocks[], int span[]) {
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0); //stack mein push karwa diye because 0th day pe isse chhota ya bada koi value nahi hai

        for(int i=1; i<stocks.length; i++) {
            int currPrice = stocks[i];
            while(!s.isEmpty() && currPrice > stocks[s.peek()]) {
                s.pop(); // agar stock ka value greater hota hai stack ke peek element se to use pop karwa dena hai so that we can get the previous high stock
            }
            if(s.isEmpty()) { //agar chhote waale elements nikalte nikalte stack empty ho jaye to
                span[i] = i+1;
            } else {
                int prevHigh = s.peek();
                span[i] = i - prevHigh; //here, prevHigh means prevHigh ka index
            }

            s.push(i);
        }
    }
    public static void main(String[] args) {
        int stocks[] = {100, 80, 60, 70, 60, 85, 100};
        int span[] = new int[stocks.length];
        stockSpan(stocks, span);

        for(int i=0; i<span.length; i++) {
            System.out.println(span[i]+" ");
        }
    }
}