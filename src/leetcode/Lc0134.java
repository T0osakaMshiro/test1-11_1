package leetcode;


public class Lc0134 {
    public static void main(String[] args){
        int [] gas = {5,1,2,3,4};
        int [] cost ={4,4,1,5,1};
        System.out.println(canCompleteCircuit(gas,cost));
    }


    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int sum = 0;
        int[] cur_gas = new int[gas.length];
        for (int i =0;i<gas.length;i++){
            cur_gas[i] =gas[i]-cost[i];
            sum+=cur_gas[i];
        }
        if(sum<0){
            return -1;
        }
        if(gas.length==1){
            return 0;
        }
        int min  = cur_gas[0];
        int sign = 1;
        int cur = cur_gas[0];
        for(int i =1 ;i<gas.length;i++){
            cur+=cur_gas[i];
            if(min>cur){
                min =cur;
                sign = (i+1)%gas.length;
            }
        }
        return sign;
    }


}
