package leetcode;

import java.util.Objects;

public class Lc0151new {
    public String reverseWords(String s) {
        String[] s1 = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i =s1.length-1;i>=0;i--){
            if(!Objects.equals(s1[i], "")){
                sb.append(s1[i]);
                sb.append(" ");
            }
        }
        return sb.substring(0,sb.length()-1);
    }
}
