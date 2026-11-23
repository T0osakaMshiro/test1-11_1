package leetcode;

/*
 * LeetCode 121. 买卖股票的最佳时机（简单）
 * 题意：prices[i] 是第 i 天股价，只允许买卖各一次（先买后卖），求最大利润；赚不到返回 0。
 * 示例：[7,1,5,3,6,4] → 5；[7,6,4,3,1] → 0；[2,1,4] → 3
 * 我的做法：固定卖出日 j，买入价取「此前最低价」；边扫边维护 min，先算利润再更新 min。
 */

public class Lc0121 {
    public static void main(String[] args){
        int[] price = {2,1,4};
        System.out.println(maxPrice(price));
    }
    public static int maxPrice(int[] price){
         if(price.length <=1){
            return 0;
        }
        int maxPrice = 0 ;
        int min =price[0];
        for(int i = 1;i <price.length ;i++) {
            if(maxPrice<price[i]-min){
                maxPrice = price[i]-min;
            }
            if (price[i] < min) {
                min = price[i];
            }
        }
        return maxPrice;
    }
}
