package practice.basics;

import java.util.Scanner;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
public class CharCount {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        String s = sc.nextLine();
        if (s.isEmpty()){
            System.out.printf("空");
            return;
        }
        List<Map.Entry<Character,Integer>> list = new ArrayList<>(count(s).entrySet());
//        list.sort((a, b) -> b.getValue() - a.getValue()); 按value排序的sort函数 降序
//        for(int i = 0;i < list.size();i++){  双层冒泡
//            for(int j = 1;j <list.size();j++ )
//            {
//                if (list.get(j-1).getValue() == list.get(j).getValue()) {
//                    if (list.get(j).getKey() < list.get(j-1).getKey()) {
//                        Map.Entry<Character, Integer> temp;
//                        temp = list.get(j-1);
//                        list.set(j-1, list.get(j));
//                        list.set(j, temp);
//                    }
//                }
//            }
//        }
        exchange(list);
        for(int i = 0;i < list.size();i++){
            System.out.printf("%c: %d%n", list.get(i).getKey(), list.get(i).getValue());
        }
    }


    public static Map<Character,Integer> count(String s){
        Map<Character, Integer> map = new HashMap<>();
        for(int i = 0;i < s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        return map;
    }
    static void exchange(List<Map.Entry<Character,Integer>> list){

        //选择排序
        for(int i = 0;i < list.size();i++){
            int maxIndex =i;
            for(int j = i+1 ; j < list.size();j++){
                if(list.get(j).getValue()>list.get(maxIndex).getValue()){
                    maxIndex = j;
                }else if(list.get(j).getValue().equals(list.get(maxIndex).getValue()) &&
                        list.get(j).getKey()<list.get(maxIndex).getKey()){
                        maxIndex = j;
                }
            }
            Map.Entry<Character,Integer> temp ;
            temp = list.get(i);
            list.set(i,list.get(maxIndex));
            list.set(maxIndex,temp);
        }


    }
}
