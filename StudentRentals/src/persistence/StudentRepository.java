package persistence;

import model.*;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * CSV-based repository implementation for Student entities.
 * Demonstrates concrete implementation of Repository pattern.
 * 
 * Complexity Analysis:
 * - save(): O(n) - must rewrite entire file
 * - findById(): O(n) - linear search through CSV
 * - findAll(): O(n) - reads entire file
 * - getNextId(): O(n) - finds max ID across all records
 * 
 * For production: Consider using HashMap cache for O(1) lookups.
 */
public class StudentRepository implements UserRepository<Student> {
    private static final String FILENAME = "studentProfiles.csv";
    private static StudentRepository instance;

    private StudentRepository() {
        ensureFileExists();
    }

    public static StudentRepository getInstance() {
        if (instance == null) {
            instance = new StudentRepository();
        }
        return instance;
    }

    private void ensureFileExists() {
        File file = new File(FILENAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Failed to create file: " + FILENAME);
            }
        }
    }

    @Override
    public void save(Student student) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME, true))) {
            writer.println(student.toCSVFormat());
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save student", e);
        }
    }

    @Override
    public Optional<Student> findById(Integer id) {
        return findAll().stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    @Override
    public Optional<Student> findByUserName(String userName) {
        return findAll().stream()
                .filter(s -> s.getUserName().equalsIgnoreCase(userName))
                .findFirst();
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(parseStudent(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + FILENAME);
        }
        return students;
    }

    @Override
    public void delete(Integer id) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (!parts[0].equals(String.valueOf(id))) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete student", e);
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME))) {
            for (String line : lines) {
                writer.println(line);
            }
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file", e);
        }
    }

    @Override
    public void update(Student student) {
        delete(student.getId());
        save(student);
    }

    @Override
    public Integer getNextId() {
        return findAll().stream()
                .mapToInt(Student::getId)
                .max()
                .orElse(0) + 1;
    }

    @Override
    public boolean validateCredentials(String userName, String password) {
        return findByUserName(userName)
                .map(s -> s.getPassword().equals(password))
                .orElse(false);
    }

    @Override
    public boolean userNameExists(String userName) {
        return findByUserName(userName).isPresent();
    }

    private Student parseStudent(String line) {
        String[] parts = line.split(",");
        return new Student(
            Integer.parseInt(parts[0]),
            parts[3],
            parts[4],
            parts[1],
            parts[2],
            Integer.parseInt(parts[5])
        );
    }
}
