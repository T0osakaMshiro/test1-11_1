package leetcode;

/*
 * LeetCode 45. 跳跃游戏 II（中等）
 * 题意：nums[i] 表示从下标 i 最多能跳的步数（可少跳）。起点是 0，
 *       求跳到最后一个下标所需的最少跳跃次数。测试用例保证一定可以到达。
 * 示例：[2,3,1,1,4] → 2；[2,3,0,1,4] → 2
 * 我的做法：按「跳了几次」分层，max[k] = 跳 k 次能到的最远下标；
 *           每层从上一层尽头 +1 扫到本层尽头，算出下一层的最远位置。
 */

public class Lc0045 {

    public static int jump(int[] nums){
        int[] max = new int[nums.length+1];
        if(nums.length <= 1)
        {
            return 0;
        }
        max[1] = nums[0];
        int count = 1;
        while (max[count]<nums.length-1){

            for(int i =max[count-1]+1 ;i> max[count-1]&&i<=max[count]&&i<=nums.length-1;i++){
                if(i+nums[i]>max[count+1]){
                    max[count+1] = i+nums[i];
                }
            }
            count++;
        }
        return count;
        }
}

