package leetcode;

public class Lc0006 {
    public String convert(String s, int numRows) {
        if(numRows==1){
            return s;
        }
        StringBuilder sb =new StringBuilder();
        int n = 0;
        for(;n<numRows;n++){
            int i = n;
            int second = 2*numRows-2-i;
            while(i<s.length()){
                sb.append(s.charAt(i));
                if(n!=0&&n!=numRows-1&&second<s.length()){
                    sb.append(s.charAt(second));
                }
                i+=2*numRows-2;
                second +=2*numRows-2;
            }

        }
        return sb.toString();
    }


}
