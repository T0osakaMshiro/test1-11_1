package leetcode;

/*
 * LeetCode 238. 除自身以外数组的乘积（中等）—— 正确写法
 * 题意：answer[i] = 除 nums[i] 外其余所有元素的乘积，O(n) 时间、不能用除法。
 * 示例：[1,2,3,4] → [24,12,8,6]；[1,2,3] → [6,3,2]
 * 做法：两遍扫描。第一遍从左往右把「左侧乘积」写进 answer；
 *       第二遍从右往左用变量 right 累乘右侧，answer[i] *= right。
 * 额外空间只有常数个变量，满足 O(1) 要求。
 */

public class Lc0238new {
    public int[] productExceptSelf(int[] nums){
        int  n = nums.length;
        int[] answer = new int[n];
        answer[0]  = 1;
        for(int i = 1;i < n;i++){
            answer[i]= answer[i-1]*nums[i-1];
        }
        int right = 1;
        for(int i =n-1;i>=0;i--){
            answer [i] *= right;
            right *= nums[i];
        }
        return answer;
    }
}
