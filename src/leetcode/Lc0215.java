package leetcode;

import java.util.PriorityQueue;

public class Lc0215 {

    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int count = 0;
        while(count<k){
            pq.offer(nums[count]);
            count++;
        }//取前k入堆
        while (count<nums.length){
            if(pq.peek()<nums[count]){
                pq.poll();
                pq.offer(nums[count]);
            }
            count++;
        }//遍历剩余
        return pq.peek();
    }




}
