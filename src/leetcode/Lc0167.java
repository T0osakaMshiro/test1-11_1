package leetcode;

public class Lc0167 {
    public int[] twoSum(int[] numbers, int target) {
        int[] answer  = new int[]{0,numbers.length-1};
        while(true){
            if(target==numbers[answer[0]]+numbers[answer[1]]){
                break;
            }
            else if(target<numbers[answer[0]]+numbers[answer[1]]){
                answer[1]--;
            }else if(target>numbers[answer[0]]+numbers[answer[1]]){
                answer[0]++;
            }
        }
        answer[0]++;
        answer[1]++;
        return answer;




    }
}
