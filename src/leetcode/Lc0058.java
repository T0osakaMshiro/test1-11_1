package leetcode;

public class Lc0058 {
    public int lengthOfLastWord(String s){
        int count =0;
        while(s.charAt(s.length()-1) == ' '){
            s = s.substring(0,s.length()-1);
        }
        for(int i =s.length()-1;i>=0;i--){
            if (s.charAt(i)!=' '){
                count++;
            }
            else {
                break;
            }
        }
        return count;
    }
}
