package leetcode;

/*
 * LeetCode 13. 罗马数字转整数（简单）
 * 题意：给定一个罗马数字字符串，转成整数。
 *       规则：通常大数在左、小数在右直接相加；若小数在左、大数在右则表示减法（如 IV=4、IX=9）。
 * 示例："MCMXCIV" → 1994（1000+900+90+4）；"III" → 3；"V" → 5
 * 我的做法：建「符号→数值」的 Map，从左往右扫，比右邻小则减，否则加。
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Lc0013 {
    public static void main(String[] args){
        String s ="";
        System.out.println(romanToInt(s));
    }


    public static int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        char[] arr = s.toCharArray();
        if(arr.length==0){
            return 0;
        }
        int num = 0;
        for(int i =0;i<arr.length-1;i++){
            if(map.get(arr[i])<map.get(arr[i+1])){
                num -= map.get(arr[i]);
            }
            else{
                num += map.get(arr[i]);
            }
        }
        num += map.get(arr[arr.length-1]);
        return num;
    }
}
