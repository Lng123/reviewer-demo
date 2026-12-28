package shop;

public interface Repository<T> {
    java.util.Optional<T> findById(Long id);
    void save(T item);
}
