package persistence;

import java.util.List;
import java.util.Optional;

/**
 * Generic repository interface demonstrating the Repository Pattern.
 * Provides abstraction over data storage implementation.
 * Key benefit: Easy to swap CSV with database without changing business logic.
 *
 * @param <T> The entity type
 * @param <ID> The primary key type
 */
public interface Repository<T, ID> {
    /**
     * Save an entity - O(n) operation where n is file size.
     */
    void save(T entity);

    /**
     * Find entity by ID - O(n) worst case with linear search.
     */
    Optional<T> findById(ID id);

    /**
     * Find all entities - O(n) file read operation.
     */
    List<T> findAll();

    /**
     * Delete entity - O(n) rewrite operation.
     */
    void delete(ID id);

    /**
     * Update entity - O(n) rewrite operation.
     */
    void update(T entity);

    /**
     * Get next available ID - O(n) operation to scan all records.
     */
    ID getNextId();
}
