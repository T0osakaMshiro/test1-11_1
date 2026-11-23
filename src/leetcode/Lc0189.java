package leetcode;

/*
 * LeetCode 189. 轮转数组（中等）
 * 题意：把数组向右轮转 k 位（k 可能大于数组长度），要求原地完成。
 * 示例：[1,2,3,4,5,6,7], k=3 → [5,6,7,1,2,3,4]；k=59 时先 k %= 7 = 3
 * 最优解：三次反转（整体 → 前 k 个 → 后 n-k 个），O(n)/O(1)。
 * 进阶：环状替换，每个元素只搬一次，按 gcd(n,k) 分组。
 */

public class Lc0189 {
    public static void main (String[] args){
        int[] arr = new int[]{1,2,3,4,5,6,7};
        Soluntion(arr,59);
        for(int i = 0; i < arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    static void Soluntion(int[] arr,int k){
            reserve(arr,0,arr.length-1);
            reserve(arr,0,(k%arr.length)-1);
            reserve(arr,k% arr.length,arr.length-1);
    }
    static void reserve(int[] arr,int i,int j){
        int left = i ,right = j;
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
