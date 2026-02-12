package STACK;

import java.util.Stack;

public class DuplicateParentheses {
    public static boolean isDuplicate(String str) {
        Stack<Character> s = new Stack<>();

        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);

            //if closing parentheses comes
            if(ch == ')') {
                int count = 0;
                while(s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if(count < 1) {
                    return true; //duplicate
                } else {
                    s.pop(); // opening pair ko pop karwana hai
                }
            } else {
                //opening
                s.push(ch);
            }
        }
        return false; //if duplicate does not exist
    }
    public static void main(String[] args) {
        //we have given a valid string
        String str = "((a+b))"; //true
        String str2 = "(a-b)"; //false
        System.out.println(isDuplicate(str));
        System.out.println(isDuplicate(str2));
    }
}
