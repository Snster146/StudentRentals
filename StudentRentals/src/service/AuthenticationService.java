package service;

import model.Student;
import model.HomeOwner;
import persistence.StudentRepository;
import persistence.HomeOwnerRepository;
import java.util.Optional;

/**
 * Authentication service - demonstrates single responsibility principle.
 * Handles user authentication separately from user management.
 */
public class AuthenticationService {
    private final StudentRepository studentRepo;
    private final HomeOwnerRepository homeOwnerRepo;

    public AuthenticationService() {
        this.studentRepo = StudentRepository.getInstance();
        this.homeOwnerRepo = HomeOwnerRepository.getInstance();
    }

    /**
     * Authenticates a student user.
     * O(n) operation - could be optimized with username index.
     */
    public Optional<Student> authenticateStudent(String userName, String password) {
        if (studentRepo.validateCredentials(userName, password)) {
            return studentRepo.findByUserName(userName);
        }
        return Optional.empty();
    }

    /**
     * Authenticates a home owner user.
     * O(n) operation.
     */
    public Optional<HomeOwner> authenticateHomeOwner(String userName, String password) {
        if (homeOwnerRepo.validateCredentials(userName, password)) {
            return homeOwnerRepo.findByUserName(userName);
        }
        return Optional.empty();
    }

    /**
     * Checks if username is available.
     * O(n) operation.
     */
    public boolean isUserNameAvailable(String userName) {
        return !studentRepo.userNameExists(userName) && !homeOwnerRepo.userNameExists(userName);
    }
}
