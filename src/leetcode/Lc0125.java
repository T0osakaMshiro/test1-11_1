package leetcode;

public class Lc0125 {
    public static void main(String[] args){
        String s ="race a car";
        System.out.println(isPalindrome(s));
    }

    public static boolean isPalindrome(String s) {
        int count = 0;
        char[] arr =  new char[s.length()];
        for(int i =0;i<arr.length;i++) {
            if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
                arr[count++] = (char) (s.charAt(i)+32);
            }
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9' || s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                arr[count++]=s.charAt(i);
            }
        }
        int left = 0;
        int right= count-1;

        while (left<right){
            if(arr[left] !=arr[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
