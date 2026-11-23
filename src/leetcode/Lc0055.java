package leetcode;

/*
 * LeetCode 55. 跳跃游戏（中等）
 * 题意：nums[i] 是「最大」跳跃长度（可以跳得更少），从下标 0 出发，判断能否到达最后一个下标。
 * 示例：[2,3,1,1,4] → true；[3,2,1,0,4] → false
 * 我的做法：维护能到达的最远下标，遍历时若当前下标超过最远可达则失败。
 */

public class Lc0055 {
    public static void main(String[] args){
        int[] arr = {3,2,1,0,0,0,0,0,0,4,0};
        System.out.println(jumpgame(arr));
    }

    public static boolean jumpgame(int[] arr){
        int max = arr[0];
        for(int i = 1; i< arr.length-1&&max>=i;i++){
            if(arr[i]+i>max){
                max = arr[i]+i;
            }
        }
        if(max< arr.length-1){
            return false;
        }else{
            return true;
        }
    }

}
