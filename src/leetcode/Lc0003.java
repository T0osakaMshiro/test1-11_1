package leetcode;

import java.util.HashMap;
import java.util.Map;

public class Lc0003 {

    public int lengthOfLongestSubstring(String s) {

        int l = 0 ,r = 0;
        int max =0;//是零无需特判
        Map<Character,Integer> map = new HashMap();
        while(r<s.length()){
            while(r<s.length()&&map.get(s.charAt(r))==null){
                map.put(s.charAt(r),r);
                r++;
            }//吞一段不重复的字符

            //算一下此时的最大长度 此时r为多一位的下标
            if(r-l>max){
                max =r-l;
            }

            if(r>=s.length()){
                break;
            }//吞到底就退出

            if(map.get(s.charAt(r))!=null){
                //二版补：从原l在表中删到此时的下标此时表中必定存在无判断
                //三版补：最后一圈删了r位的字符没法比较，同下
                int top = map.get(s.charAt(r));
                for(int  i = l; i<=top;i++){
                    map.remove(s.charAt(i));
                }
                //r已删,循环结束时i=上面+1；
                l =top+1;

            }

        }

    return max;




    }

}
