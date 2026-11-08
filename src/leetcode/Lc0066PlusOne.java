package leetcode;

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
