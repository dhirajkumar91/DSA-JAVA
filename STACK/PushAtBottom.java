package STACK;

import java.util.Stack;

public class PushAtBottom {
    public static void pushAtBottom(Stack<Integer> s, int data) {
        if(s.isEmpty()) { //jab stack empty hoga
            s.push(data); //stack mein push kar denge data ko
            return;
        }
        int top = s.pop(); //upar jaate hue har element ko remove karna hai
        pushAtBottom(s, data); //uske baad agle level ke liye call lagani hai
        s.push(top); //waapas aate hue stack se jo element nikala tha use push kar denge
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtBottom(s, 4);
        while(!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}
