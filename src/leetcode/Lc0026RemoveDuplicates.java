package leetcode;

/*
 * LeetCode 26. 删除有序数组中的重复项（简单）
 * 题意：非严格递增数组 nums，原地删除重复项，使每个元素只出现一次，返回新的长度。
 *       元素的相对顺序必须保持一致，超出新长度的部分不用管。
 * 示例：[1,1,2] → 返回 2，nums 前两项变成 [1,2]
 *       [0,0,1,1,1,2,2,3,3,4] → 返回 5
 * 要求：原地修改，O(1) 额外空间。快慢指针，快指针扫、慢指针写。
 */

/**
 * 力扣 26. 删除有序数组中的重复项
 * <p>
 * 输入：有序数组 nums
 * 输出：去重后长度 k，且 nums 前 k 个元素为去重结果
 * <p>
 * 原始实现保留（双指针），仅新增空数组保护。
 */
public class Lc0026RemoveDuplicates {

    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int fast = 1, count = 0;
        for (; fast < nums.length; fast++) {
            if (nums[fast] != nums[count]) {
                count++;
                nums[count] = nums[fast];
            }
        }
        return count + 1;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2};
        int k = new Lc0026RemoveDuplicates().removeDuplicates(nums);
        System.out.println("k = " + k + " , nums = " + java.util.Arrays.toString(nums));
    }
}
