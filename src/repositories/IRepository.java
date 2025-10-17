package repositories;

import java.util.List;

/**
 * Generic repository interface
 * CRUD əməliyyatları üçün
 */
public interface IRepository<T> {
    boolean add(T entity);
    boolean remove(String id);
    T findById(String id);
    List<T> getAll();
}
