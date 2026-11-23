package leetcode;

/*
 * LeetCode 27. 移除元素（简单）
 * 题意：原地移除所有等于 val 的元素，返回新长度，元素相对顺序可变。
 * 示例：[3,2,2,3], val=3 → 返回 2，nums 前两项为 [2,2]
 * 要求：原地修改，O(1) 额外空间。快慢指针覆盖写。
 */

/**
 * 力扣 27. 移除元素
 * <p>
 * 输入：数组 nums 和目标值 val
 * 输出：剩余长度 k，且 nums 前 k 个元素为不等于 val 的元素
 */
public class Lc0027RemoveElement {

    public int removeElement(int[] nums, int val) {
        int count = 0, fast = 0;
        for (; fast < nums.length; fast++) {
            if (nums[fast] != val) {
                nums[count] = nums[fast];
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        int k = new Lc0027RemoveElement().removeElement(nums, 3);
        System.out.println("k = " + k + " , nums = " + java.util.Arrays.toString(nums));
    }
}
