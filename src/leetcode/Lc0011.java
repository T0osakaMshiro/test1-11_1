package leetcode;

public class Lc0011 {
    public int maxArea(int[] height) {
    int n =height.length;
    int max = 0;
    int left = 0;
    int right = n-1;

    while (left<right){
        int s =(right-left)*Math.min(height[left],height[right]);
        if(s>max){
            max = s;
        }
        if(height[left]<height[right]){
            left++;
        }else if(height[left]>height[right]){
            right--;
        }else {
            left++;
            right--;
        }
    }
        return max;
    }

}
