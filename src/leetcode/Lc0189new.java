package leetcode;

public class Lc0189new {
    public int[] swap3(int[] arr,int k){
        k %=arr.length;
        swap(arr,0,arr.length-1);
        swap(arr,k,arr.length-1);
        swap(arr,0,k-1);
        return arr;

    }
    public static void swap(int[] arr,int left,int right){
        while(left<right){
            int temp = arr[right];
            arr[right] = arr[left];
            arr[left] = temp;
            left++;
            right--;
        }
    }



}
