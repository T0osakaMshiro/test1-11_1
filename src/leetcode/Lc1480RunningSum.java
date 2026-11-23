package leetcode;

/*
 * LeetCode 1480. 一维数组的动态和（简单）
 * 题意：返回数组的前缀和，runningSum[i] = nums[0] + ... + nums[i]。
 * 示例：[1,2,3,4] → [1,3,6,10]；[3,1,2,10,1] → [3,4,6,16,17]
 * 我的做法：一趟循环原地累加，O(n)/O(1)。
 */

import java.util.ArrayList;

/**
 * 力扣 1480. 一维数组的动态和
 * <p>
 * 输入：[1,2,3,4]
 * 输出：[1,3,6,10]
 * <p>
 * 说明：这里保留了最初的递归写法 retu()（复杂度 O(n^2)）作为对照，
 * 只补了 main 里的测试数据，并用副本避免"边算边覆盖"。
 */
public class Lc1480RunningSum {

    public int[] runningSum(int[] nums) {
        int[] res = new int[nums.length];
        res[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            res[i] = res[i - 1] + nums[i];
        }
        return res;
    }

    static int retu(ArrayList<Integer> list, int num) {
        if (num == 0) {
            return list.get(0);
        }
        return retu(list, num - 1) + list.get(num);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};

        ArrayList<Integer> list = new ArrayList<>();
        for (int v : nums) {
            list.add(v);
        }
        ArrayList<Integer> recursive = new ArrayList<>(list);
        for (int i = recursive.size() - 1; i >= 0; i--) {
            recursive.set(i, retu(list, i));
        }

        System.out.println("递归版: " + recursive);
        System.out.println("循环版: " + java.util.Arrays.toString(new Lc1480RunningSum().runningSum(nums)));
    }
}
