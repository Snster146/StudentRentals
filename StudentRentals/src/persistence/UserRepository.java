package persistence;

import model.User;
import java.util.List;
import java.util.Optional;

/**
 * Specialized repository for User entities.
 * Demonstrates interface segregation principle.
 */
public interface UserRepository<T extends User> extends Repository<T, Integer> {
    /**
     * Find user by username - O(n) operation.
     */
    Optional<T> findByUserName(String userName);

    /**
     * Validate user credentials - O(n) operation.
     */
    boolean validateCredentials(String userName, String password);

    /**
     * Check if username already exists - O(n) operation.
     */
    boolean userNameExists(String userName);
}
