package model;

/**
 * Represents a student user with role-specific behavior.
 * Demonstrates inheritance and polymorphism.
 */
public class Student extends User {
    
    /**
     * Constructor using builder pattern delegated to User.
     */
    public Student(int id, String firstName, String lastName, String userName, String password, int age) {
        super(id, firstName, lastName, userName, password, age);
    }

    @Override
    public String getUserRole() {
        return "STUDENT";
    }

    /**
     * Creates a formatted string representation for CSV storage.
     */
    public String toCSVFormat() {
        return String.format("%d,%s,%s,%s,%s,%d", 
            getId(), getUserName(), getPassword(), getFirstName(), getLastName(), getAge());
    }
}
