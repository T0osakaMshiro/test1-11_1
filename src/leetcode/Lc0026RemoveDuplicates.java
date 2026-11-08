package leetcode;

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
