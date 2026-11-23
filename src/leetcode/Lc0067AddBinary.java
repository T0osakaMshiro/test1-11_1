package leetcode;

/*
 * LeetCode 67. 二进制求和（简单）
 * 题意：给两个二进制字符串 a 和 b，返回它们相加之和的二进制字符串。
 * 示例："11"+"1" → "100"；"1010"+"1011" → "10101"；"0"+"0" → "0"
 * 注意：长度不等要先补前导 0；进位可能一直传到最高位之外；不能转成数字做（会溢出）。
 */


public class Lc0067AddBinary {
    public static void main(String[] args){
        Lc0067AddBinary s = new Lc0067AddBinary();
        System.out.println(s.addBinary("1111111111", "1"));       // 期望 10000000000
        System.out.println(s.addBinary("1010", "1011"));  // 期望 10101
        System.out.println(s.addBinary("0", "0"));        // 期望 0
        System.out.println(s.addBinary("1", "11"));
    }

    public String addBinary(String a, String b) {

        while(a.length()<b.length()){
            a = '0'+ a ;
        }
        while(b.length()<a.length()){
            b = '0'+ b ;
        }
        int[] arr = new int[a.length()];
        int sign = 0;
        for(int i = a.length()-1; i>=0 ;i--){
            arr[i] += a.charAt(i)+b.charAt(i)-'0'-'0';
            if(arr[i]>=2){
                arr[i] = arr[i]%2;
                if(i == 0){
                    sign = 1;
                }
                else{
                    arr[i-1]+=1;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int v :arr){
            sb.append(v);
        }
        String s = sb.toString();
        if(sign ==1){
            s ='1'+s;
        }

        return s;

    }

}
