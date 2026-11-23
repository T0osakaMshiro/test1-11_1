package leetcode;

/*
 * LeetCode 67. 二进制求和（简单）—— 11/19 复测版，不看原代码重写
 * 题意：给两个二进制字符串，返回和的二进制字符串。
 * 示例："11"+"1" → "100"；70 位长串相加 → 71 位（不能用 int/long 转）
 * 复测结果：1 版、9/9 全过，约 23–26 分钟。
 */

public class Lc0067Retest {


        public static void main(String[] args) {
            String[][] cases = {
                    {"11", "1", "100"},
                    {"1010", "1011", "10101"},
                    {"0", "0", "0"},
                    {"0", "1", "1"},
                    {"1", "111", "1000"},
                    {"1111", "1", "10000"},
                    {"100", "110010", "110110"},
                    {"1010000010010011011001000001010111101101110110111011110000000000000000",
                            "1101010010111011100011111001100010101000011010111010100000110110110011",
                            "1010101010101010101010101010101010101010101010101010101010101010"}
            };

            int pass = 0;
            for (String[] c : cases) {
                String got = add(c[0], c[1]);
                boolean ok = got.equals(c[2]);
                if (ok) pass++;
                System.out.printf("%s  %s + %s = %s（期望 %s）%n",
                        ok ? "PASS" : "FAIL", c[0], c[1], got, c[2]);
            }
            System.out.println("通过 " + pass + "/" + cases.length);
        }



    public static String add(String str1, String str2){
        while(str1.length()!=str2.length()){
            if(str1.length()<str2.length()){
                str1 = '0' + str1;
            }
            else{
                str2 = '0' + str2;
            }
        }
        int sign = 0;
        char[] arr1 =  str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        for(int i = str1.length()-1;i>=0;i--){

            if (arr1[i]+arr2[i]-'0'-'0'>=2){
                if(i == 0){
                    sign = 1;
                }else {
                    arr1[i-1] +=1;
                }
                arr1[i] = (char) ((arr1[i]+arr2[i])%'0'%2+'0');
            }
            else {
                arr1[i] =(char) (arr1[i]+arr2[i]-'0');
            }

        }
        String num = new String(arr1);
        if(sign == 0){
            return num;
        }
        else {
            return '1'+num;
        }
    }
}
