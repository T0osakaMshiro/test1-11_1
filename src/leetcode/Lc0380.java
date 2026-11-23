package leetcode;

/*
 * LeetCode 380. O(1) 时间插入、删除和获取随机元素（中等）
 * 题意：实现 RandomizedSet，支持 insert(val)、remove(val)、getRandom()，平均 O(1)。
 * 示例：insert(1)=true；remove(2)=false；insert(2)=true；getRandom()=2；
 *       remove(1)=true；insert(2)=false；getRandom()=2
 * 做法：ArrayList 存值 + HashMap<值, 下标>。删除时把最后一个元素搬到被删位置，再删尾部。
 * 关键：判存在只能用 containsKey（0 是合法下标，不能拿 0 当「不存在」）。
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Lc0380 {
    private  Map<Integer,Integer> map;
    private ArrayList<Integer> list;

    public Lc0380() {
        map = new HashMap<>() ;
        list = new ArrayList<>();
    }
    public boolean insert(int val) {
        if (this.map.containsKey(val)){
            return false;
        }
        else {
            list.add(val);
            map.put(val, list.size() - 1);
            return true;
        }
    }
    public boolean remove(int val) {
    if(!map.containsKey(val)){
        return false;
    }else{
        if(map.getOrDefault(val,0)==list.size()-1){
            list.remove(list.size() -1);
            map.remove(val);
        }
        else{
            list.set(map.get(val),list.get(list.size()-1));
            map.put(list.get(list.size()-1),map.get(val));
            list.remove(list.size()-1);
            map.remove(val);
        }
        return true;
    }


    }
    Random rand = new Random();
    public int getRandom() {

        int i = rand.nextInt(list.size());
        return list.get(i);
    }

}
