package leetcode;

/*
 * LeetCode 238. 除自身以外数组的乘积（中等）
 * 题意：返回数组 answer，其中 answer[i] 等于 nums 中除 nums[i] 之外所有元素的乘积。
 *       要求 O(n) 时间，且不能用除法。
 * 示例：[1,2,3,4] → [24,12,8,6]；[1,2,3,0] → [0,0,0,6]
 * 本文件是早期尝试版（双向夹逼 + n==2 特判），随机对拍失败率约 34%，保留作对照。
 */

public class Lc0238 {


    public int[] productExceptSelf(int[] nums){
        int  n = nums.length;
        int[] answer = new int[n];
        int left = 1;
        int left_cur = 0;
        int right = n-2;
        int right_cur = 0;
        answer[0] = 1;
        answer[n-1] = 1;
        if(n==2){
            answer[1] = nums[0];
            answer[0] = nums[1];
        }
      while (left<n&&right>=0){
        if(left<right){
            answer[left] = answer[left-1]*nums[left-1];
            left_cur = answer[left-1]*nums[left-1];
            answer[right] =answer[right+1]*nums[right+1];
            right_cur = answer[right+1]*nums[right+1];
        }
        else {
            answer[left] *=left_cur*nums[left-1];
            left_cur =left_cur*nums[left-1];

            answer[right] *=right_cur*nums[right+1];
            right_cur = right_cur*nums[right+1];

        }
        left++;
        right--;
        }

        return answer;


    }


}
