package model;

/**
 * Represents a home owner user with role-specific behavior.
 * Demonstrates inheritance and polymorphism.
 */
public class HomeOwner extends User {
    
    /**
     * Constructor using builder pattern delegated to User.
     */
    public HomeOwner(int id, String firstName, String lastName, String userName, String password, int age) {
        super(id, firstName, lastName, userName, password, age);
    }

    @Override
    public String getUserRole() {
        return "HOME_OWNER";
    }

    /**
     * Creates a formatted string representation for CSV storage.
     */
    public String toCSVFormat() {
        return String.format("%d,%s,%s,%s,%s,%d", 
            getId(), getUserName(), getPassword(), getFirstName(), getLastName(), getAge());
    }
}
