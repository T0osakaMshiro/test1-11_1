package leetcode;

/*
 * LeetCode 80. 删除有序数组中的重复项 II（中等）
 * 题意：非严格递增数组 nums，原地删除重复项，使每个元素最多出现两次，返回新长度。
 * 示例：[1,1,1,2,2,3] → 5，nums 前五项为 [1,1,2,2,3]
 *       [0,0,1,1,1,1,2,3,3] → 7
 * 要求：原地修改，O(1) 额外空间。
 * 关键：count 表示「待写入位置」还是「已写入下标」，这一处语义同时决定比较式和返回值。
 */

public class Lc0080RemoveDuplicatesII {
    public static void main(String[] args){
        int[] arr = new int[]{0,0,1,1,1,1,2,3,3};
        Solution s = new Solution();
        System.out.println(s.removeDuplicates(arr));
        for(int v =0;v<s.removeDuplicates(arr);v++){
            System.out.print(" "+arr[v]);
        }
    }

}
class Solution {
    public int removeDuplicates(int[] nums) {
        int count , fast = 2;
        if(nums.length<=1){
            count =nums.length;
        } else  {
            count = 2;
        }
        while (fast < nums.length){
            if(nums[count-2] != nums[fast]) {
                nums[count] = nums[fast];
                count++;
            }
            fast++;
        }
        return count;
    }
}