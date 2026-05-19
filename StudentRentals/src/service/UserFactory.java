package service;

import model.Student;
import model.HomeOwner;
import persistence.StudentRepository;
import persistence.HomeOwnerRepository;

/**
 * Factory Pattern implementation for creating User objects.
 * Centralizes user creation logic and ensures consistent validation.
 */
public class UserFactory {
    private final StudentRepository studentRepo;
    private final HomeOwnerRepository homeOwnerRepo;

    public UserFactory() {
        this.studentRepo = StudentRepository.getInstance();
        this.homeOwnerRepo = HomeOwnerRepository.getInstance();
    }

    /**
     * Creates and persists a new student user.
     * Validates username uniqueness before creation.
     */
    public Student createStudent(String firstName, String lastName, String userName, 
                                 String password, int age) {
        if (studentRepo.userNameExists(userName)) {
            throw new IllegalArgumentException("Username already exists: " + userName);
        }

        int id = studentRepo.getNextId();
        Student student = new Student(id, firstName, lastName, userName, password, age);
        studentRepo.save(student);
        return student;
    }

    /**
     * Creates and persists a new home owner user.
     * Validates username uniqueness before creation.
     */
    public HomeOwner createHomeOwner(String firstName, String lastName, String userName, 
                                     String password, int age) {
        if (homeOwnerRepo.userNameExists(userName)) {
            throw new IllegalArgumentException("Username already exists: " + userName);
        }

        int id = homeOwnerRepo.getNextId();
        HomeOwner owner = new HomeOwner(id, firstName, lastName, userName, password, age);
        homeOwnerRepo.save(owner);
        return owner;
    }
}
