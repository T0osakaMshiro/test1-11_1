package practice.collections;

import java.util.List;

public class GenericMethods {
    public static <T> T lastOr(List<T> list, T def) {
        if(list.isEmpty()){
            return def;
        }
        else {
            return list.get(list.size()-1);
        }
    }
    public static <T> Pair<T,T> both(T x, T y) {
        return new Pair<>(x,y);
    }
}
