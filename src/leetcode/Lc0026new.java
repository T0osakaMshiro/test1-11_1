package leetcode;

public class Lc0026new {
    public int removeDuplicates(int[] nums) {
        int read = 0;
        int write = 0;
        while(read<nums.length){
            int count = 0;
            int start = nums[read];
            while(read<nums.length&&start==nums[read]){
                count++;
                read++;
            }
            if(count==1){
                nums[write++]=start;
            }
        }
        return write;
    }
}
