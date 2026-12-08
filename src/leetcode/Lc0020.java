package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

public class Lc0020 {
    public boolean isValid(String s) {

        Deque<Character> st = new ArrayDeque<>();

        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)=='('||s.charAt(i)=='{'||s.charAt(i)=='['){
                st.push(s.charAt(i));
            }
            else if (!st.isEmpty()){
                if(s.charAt(i)==')'){
                    if (st.peek()=='('){
                        st.pop();
                    }
                    else {
                        return false;
                    }
                }
                else if (s.charAt(i)=='}'){
                    if (st.peek()=='{'){
                        st.pop();
                    }
                    else {
                        return false;
                    }
                }
                else if (s.charAt(i)==']'){
                    if (st.peek()=='['){
                        st.pop();
                    }
                    else {
                        return false;
                    }
                }
            }
            else {
                return false;
            }
        }
        return st.isEmpty();
    }
}
