package leetcode;

import java.util.HashMap;
import java.util.Map;

public class Lc0012 {


    public String intToRoman(int num) {
        Map<String,Integer> map = new HashMap<>();
        String[] str = new String[]{"I","IV","V","IX","X","XL","L","XC","C","CD","D","CM","M"};
        String sb="";
        int[] n = new int[]{1,4,5,9,10,40,50,90,100,400,500,900,1000};
        int i = 12;
        while(num>0){
            if(num>=n[i]){
                num-=n[i];
                sb+=str[i];
            }
            else {
                i--;
            }

        }
        return sb.toString();
    }


}
