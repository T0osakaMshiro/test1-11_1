package leetcode;

/*
 * LeetCode 14. 最长公共前缀（简单）
 * 题意：给一个字符串数组，找出所有字符串的最长公共前缀；不存在则返回空串。
 * 示例：["flower","flow","flight"] → "fl"；["dog","racecar","car"] → ""
 * 边界：空数组 → ""；只有一个字符串 → 它自己
 * 我的做法：拿第一个当基准，逐个字符比对，不匹配就返回已匹配部分。
 */

public class Lc0014 {
    public static String loongestCommonPrefix(String[] strs){
        String sback= "";
        if (strs.length==1){
            return strs[0];
        }
        int min = strs[0].length();
        for(int i = 1;i<strs.length;i++){
            if(strs[i].length()<min){
                min =strs[i].length();
            }
        }
        for(int i =0; i < min;i++){
            for(int j = 0;j<strs.length-1;j++){
                if (strs[j].charAt(i)!=strs[j+1].charAt(i))
                {
                    return sback;
                }
                if(j==strs.length-2){
                sback = sback+strs[j].charAt(i);
                }
            }
        }
    return sback;
    }
}
