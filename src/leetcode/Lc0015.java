package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Lc0015 {
    public List<List<Integer>> threeSum(int[] nums) {
            List<List<Integer>>  list = new ArrayList<>();
            Arrays.sort(nums);
            int n = nums.length;
            int i = 0;
            while (i<n){
                if (nums[i]>0){
                    break;
                }
                while(i<n&&i>0&&nums[i]==nums[i-1]){
                    i++;
                    continue;
                }
                if(i>=n){
                    i++;
                }
                int left = i+1;
                int right = n-1;

                while (left<right){
                    if(nums[i]+nums[left]+nums[right]==0){
                        List<Integer> lis1= new ArrayList<>(Arrays.asList(nums[i],nums[left++],nums[right--]));
                        list.add(lis1);
                        while(left<right&&nums[left]==nums[left-1]){
                            left++;
                        }
                        while (left<right&&nums[right]==nums[right+1]){
                            right--;
                        }
                    }
                    else if(nums[i]+nums[left]+nums[right]<0){
                        left++;
                    }
                    else {
                        right--;
                    }
                }
                i++;
            }
            return list;
    }
}
