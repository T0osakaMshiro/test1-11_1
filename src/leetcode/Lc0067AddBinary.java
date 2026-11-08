package leetcode;

/**
 * 力扣 67 · 二进制求和
 * 注意：逻辑原样迁移自旧文件 leco4.java，尚未修复（当前会数组越界），单独一轮再改。
 */
public class Lc0067AddBinary {

    public String count(String a, String b) {
        int max = b.length();
        int min = a.length();
        int sign = 0;
        if (a.length() > b.length()) {
            max = a.length();
            min = b.length();
            sign = 1;
        }
        int[] arr = new int[max + 1];
        for (int i = min + 1; i <= max; i++) {
            arr[max - i] += a.charAt(a.length() - 1 - i) + b.charAt(b.length() - 1 - i) - '0' - '0';
            if (arr[max - i] >= 2) {
                arr[max - i] = arr[max - i] % 2;
                arr[max - i - 1]++;
            }
        }
        for (int i = 0; i <= min; i++) {
            if (sign == 0) {
                arr[max - i] += b.charAt(b.length() - 1 - i) - '0';
            } else {
                arr[max - i] += a.charAt(a.length() - 1 - i) - '0';
            }
            if (arr[max - i] >= 2) {
                arr[max - i] = arr[max - i] % 2;
                arr[max - i - 1]++;
            }
        }
        StringBuilder sb = new StringBuilder();
        int i;
        if (arr[0] == 0) {
            i = 1;
        } else {
            i = 0;
        }
        for (; i < max + 1; i++) {
            sb.append(arr[i]);
        }
        return sb.toString();
    }
}
