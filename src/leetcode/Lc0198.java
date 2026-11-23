package leetcode;

/*
 * LeetCode 198. 打家劫舍（中等）
 * 题意：沿街房屋金额 nums[i]，相邻两间不能同时偷，求能偷到的最大金额。
 * 示例：[1,2,3,1] → 4；[2,7,9,3,1] → 12；[2,7,9,3,1,5,6] → 18
 * 我的做法：状态机 DP，money[i][0] = 不偷第 i 间，money[i][1] = 偷第 i 间。
 *           money[i][0] = max(前一行两列)；money[i][1] = money[i-1][0] + nums[i]
 */



public class Lc0198 {
    public static void main(String[] args){
        int[] arr =new int[]{5};
        System.out.println(rob(arr));
    }

//1 2 3 4   1  2  13 14 24    i-1
    public static int rob(int[] nums){
        int[][] money = new int[nums.length][2];

        if (nums.length==1){
            return nums[0];
        }
        else{
            money[0][0] = 0;
            money[0][1] = nums[0] ;
        for(int i = 1 ;i <nums.length ;i++){

            money[i][0] = Math.max(money[i-1][1],money[i-1][0]);
            money[i][1] = money[i-1][0]+nums[i];
        }
        }
        return Math.max(money[nums.length-1][0],money[nums.length-1][1]);
    }
}
