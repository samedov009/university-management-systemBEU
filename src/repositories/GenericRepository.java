package repositories;

import java.util.*;

/**
 * Generic repository
 */
public class GenericRepository<T> implements IRepository<T> {

    protected final Map<String, T> storage = new HashMap<>();
    private final IdExtractor<T> idExtractor;

    public GenericRepository(IdExtractor<T> idExtractor) {
        this.idExtractor = idExtractor;
    }

    @Override
    public boolean add(T entity) {
        if (entity == null) return false;
        storage.put(idExtractor.getId(entity), entity);
        return true;
    }

    @Override
    public boolean remove(String id) {
        return storage.remove(id) != null;
    }

    @Override
    public T findById(String id) {
        return storage.get(id);
    }

    @Override
    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }

    // Functional interface to extract ID
    public interface IdExtractor<T> {
        String getId(T entity);
    }
}
