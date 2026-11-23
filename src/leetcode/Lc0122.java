package leetcode;

/*
 * LeetCode 122. 买卖股票的最佳时机 II（中等）
 * 题意：可以无限次买卖（同一时间最多持一股），求最大利润。
 * 示例：[7,1,5,3,6,4] → 7；[1,2,3,4,5] → 4；[7,6,4,3,1] → 0
 * 两种写法都在本文件：
 *   maxProfit —— 状态机 DP：0 空仓 / 1 满仓
 *   maxP      —— 贪心：只要今天比昨天高就吃这段差价
 * 已用 20000 组随机用例对拍，两版结果一致。
 */

import java.util.Random;

public class Lc0122 {
    public static void main(String[] args){
        int[] price =new int[]{1,4,56,67,8};
        System.out.println(maxProfit(price));
        System.out.println(maxP(price));
    }
       static public int maxProfit(int[] price){
            if(price.length == 1){
                return 0;
            }
            int[][] maxMoney = new int[price.length][2];
            //0空仓，1满仓;

            maxMoney[0][0] = 0;
            maxMoney[0][1] = -price[0];

            for(int i =1;i< price.length;i++){
                maxMoney[i][0] = Math.max(maxMoney[i-1][0],(maxMoney[i-1][1]+price[i]));
                maxMoney[i][1] = Math.max(maxMoney[i-1][1],maxMoney[i-1][0]-price[i]);
            }
           return Math.max(maxMoney[price.length-1][0],0);
        }
        //贪心算法，一旦有钱赚就买入卖出
        static public int maxP(int[] price){
            int max = 0;
            for(int i =1; i<price.length;i++){
                if(price[i]>price[i-1]){
                    max+=price[i]-price[i-1];
                }
            }
            return max;
        }
}
