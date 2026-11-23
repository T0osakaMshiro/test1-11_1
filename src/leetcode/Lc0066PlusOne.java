package leetcode;

/*
 * LeetCode 66. 加一（简单）
 * 题意：用一个数组表示一个非负整数（高位在左，无前导 0），给这个整数加一，返回结果数组。
 * 示例：[1,2,3] → [1,2,4]；[9,9,9] → [1,0,0,0]；[9] → [1,0]
 * 注意：全是 9 时要进位多出一位，得新建更长的数组。
 */

/**
 * 力扣 66. 加一
 * <p>
 * 输入：各位数字组成的数组
 * 输出：加一后的数组（全 9 时长度 +1）
 */
public class Lc0066PlusOne {

    public int[] plusOne(int[] digits) {
        digits[digits.length - 1] += 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 10) {
                return digits;
            }
            if (i == 0) {
                int[] newDigits = new int[digits.length + 1];
                newDigits[0] = 1;
                return newDigits;
            }
            digits[i] = digits[i] % 10;
            digits[i - 1] += 1;
        }
        return digits;
    }

    public static void main(String[] args) {
        int[][] cases = {{1, 2, 3}, {4, 3, 2, 1}, {9}, {9, 9}, {9, 9, 9}};
        for (int[] c : cases) {
            int[] r = new Lc0066PlusOne().plusOne(c.clone());
            System.out.println(java.util.Arrays.toString(c) + " -> " + java.util.Arrays.toString(r));
        }
    }
}
