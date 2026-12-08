package leetcode;

public class Lc0209 {

    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        int n = nums.length;
        int sum = 0;
        while(right < n ){
            while (right<n&&sum<target){
                sum+=nums[right];
                right++;
            }
            if(right==n){
                if(sum<target){
                    break;
                }
            }
            while(sum>=target){
                min = Math.min(min,right-left);
                sum-=nums[left++];
            }
        }
        return  min == Integer.MAX_VALUE ? 0:min;
    }


}
