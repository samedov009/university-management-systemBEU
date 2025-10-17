package repositories;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Proxy repository with cache
 * Məqsəd: tez-tez oxunan datanı yaddaşda saxlamaq
 */
public class CachedRepository<T> implements IRepository<T> {

    private final IRepository<T> realRepository;
    private final Map<String, T> cache = new HashMap<>();

    public CachedRepository(IRepository<T> realRepository) {
        this.realRepository = realRepository;
    }

    @Override
    public boolean add(T entity) {
        boolean result = realRepository.add(entity);
        if (result) {
            cache.put(getId(entity), entity);
        }
        return result;
    }

    @Override
    public boolean remove(String id) {
        cache.remove(id);
        return realRepository.remove(id);
    }

    @Override
    public T findById(String id) {
        return cache.computeIfAbsent(id, realRepository::findById);
    }

    @Override
    public List<T> getAll() {
        return realRepository.getAll();
    }

    private String getId(T entity) {
        try {
            return (String) entity.getClass().getMethod("getId").invoke(entity);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
