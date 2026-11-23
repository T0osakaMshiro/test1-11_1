package leetcode;

/*
 * LeetCode 274. H 指数（中等）
 * 题意：H 指数定义——至少有 h 篇论文各被引用至少 h 次，取最大的 h（h 是篇数，不必等于某篇引用数）。
 * 示例：[3,0,6,1,5] → 3；[100] → 1；[5,5,5] → 3
 * 我的做法：升序排序后从前往后找第一个满足「n-i <= citations[i]」的位置，那里的 n-i 就是答案。
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Lc0274 {

    public static void main(String[] args){
        int[] arr = {5,5,5};
        System.out.println(hNum(arr));
    }

    public static int hNum(int[] citations){
        Arrays.sort(citations);
        int max = 0;
        for(int i = 0 ; i < citations.length;i++ ){
            if(citations.length-i<=citations[i]){
                max = citations.length-i;
                break;
            }
        }
    return max;
    }
}
