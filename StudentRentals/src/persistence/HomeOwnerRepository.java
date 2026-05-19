package persistence;

import model.*;
import java.io.*;
import java.util.*;

/**
 * CSV-based repository implementation for HomeOwner entities.
 * Demonstrates concrete implementation of Repository pattern.
 * 
 * Complexity Analysis (same as StudentRepository):
 * - save(): O(n)
 * - findById(): O(n)
 * - findAll(): O(n)
 * - getNextId(): O(n)
 */
public class HomeOwnerRepository implements UserRepository<HomeOwner> {
    private static final String FILENAME = "homeOwnersProfiles.csv";
    private static HomeOwnerRepository instance;

    private HomeOwnerRepository() {
        ensureFileExists();
    }

    public static HomeOwnerRepository getInstance() {
        if (instance == null) {
            instance = new HomeOwnerRepository();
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
    public void save(HomeOwner homeOwner) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME, true))) {
            writer.println(homeOwner.toCSVFormat());
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save home owner", e);
        }
    }

    @Override
    public Optional<HomeOwner> findById(Integer id) {
        return findAll().stream()
                .filter(h -> h.getId() == id)
                .findFirst();
    }

    @Override
    public Optional<HomeOwner> findByUserName(String userName) {
        return findAll().stream()
                .filter(h -> h.getUserName().equalsIgnoreCase(userName))
                .findFirst();
    }

    @Override
    public List<HomeOwner> findAll() {
        List<HomeOwner> homeOwners = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    homeOwners.add(parseHomeOwner(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + FILENAME);
        }
        return homeOwners;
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
            throw new RuntimeException("Failed to delete home owner", e);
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
    public void update(HomeOwner homeOwner) {
        delete(homeOwner.getId());
        save(homeOwner);
    }

    @Override
    public Integer getNextId() {
        return findAll().stream()
                .mapToInt(HomeOwner::getId)
                .max()
                .orElse(0) + 1;
    }

    @Override
    public boolean validateCredentials(String userName, String password) {
        return findByUserName(userName)
                .map(h -> h.getPassword().equals(password))
                .orElse(false);
    }

    @Override
    public boolean userNameExists(String userName) {
        return findByUserName(userName).isPresent();
    }

    private HomeOwner parseHomeOwner(String line) {
        String[] parts = line.split(",");
        return new HomeOwner(
            Integer.parseInt(parts[0]),
            parts[3],
            parts[4],
            parts[1],
            parts[2],
            Integer.parseInt(parts[5])
        );
    }
}
