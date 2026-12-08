package practice.collections;

import java.util.List;
import java.util.Optional;

public interface Repository <T> {
    void save(T item);
    List<T> findAll();
    Optional<T> findFirst(java.util.function.Predicate<T> p);
    int size();
}
