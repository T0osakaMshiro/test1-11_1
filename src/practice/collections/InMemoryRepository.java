package practice.collections;

import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

public class InMemoryRepository <T> implements Repository<T>{
    private  final ArrayList<T> list = new ArrayList<>();

    @Override
    public void save(T item) {
        list.add(item);
    }
    @Override
    public List<T> findAll(){
        return List.copyOf(list);
    }
    @Override
    public Optional<T> findFirst(java.util.function.Predicate<T> p){
        for(T item: list){
            if(p.test(item)){
                return Optional.of(item);
            }

        }
        return Optional.empty();
    }

    @Override
    public int size(){
        return list.size();
    }
}
