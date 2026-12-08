package leetcode;

import java.util.ArrayList;
import java.util.List;

public class MinStack {
    private   List<Integer> list;
    private   List<Integer> min;
    public MinStack() {
        list = new ArrayList<>();
        min = new ArrayList<>();
    }
    public void push(int val) {
        list.add(val);
        if(min.isEmpty()){
            min.add(val);
        }else if (min.get(min.size()-1)<val){
            min.add(min.get(min.size()-1));
        }
        else {
            min.add(val);
        }
    }

    public void pop() {
        list.remove(list.size()-1);
        min.remove(min.size()-1);
    }
    public int top() {
        return list.get(list.size()-1);
    }
    public int getMin() {
        return min.get(min.size()-1);
    }
}
