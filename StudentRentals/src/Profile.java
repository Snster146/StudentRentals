import java.util.*;

public class Profile {

    private String firstName;
    private String lastName;
    private String userName;
    private String password;
    private int age;

    public void createAccount() {
        Scanner scanner;

        while (true) {

            scanner = new Scanner(System.in);
            System.out.println("Enter First Name");
            firstName = scanner.nextLine();

            System.out.println("Enter Last Name");
            lastName = scanner.nextLine();

            System.out.println("Enter UserName");
            userName = scanner.nextLine();

            System.out.println("Enter Password");
            password = scanner.nextLine();

            System.out.println("Enter Age");

            try {
                age = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Age must be a number!");
                continue;
            }
            break;
        }
        boolean validCredentials = validateCredentials(firstName, lastName, userName, password, age);
        if (!validCredentials) {
            createAccount();
        } else {
            saveAccount(this);
        }

        return;

    }

    public boolean validateCredentials(String firstname, String lastname, String userName, String password, int age) {
        // implement logic for validation now

        if (firstname.length() > 50 || lastname.length() > 50) {
            System.out.println("First and last name should be less than 50 characters");
        } else if (userName.length() > 50) {
            System.out.println("Username should be less than 50 characters");
        } else if (userName.contains(" ")) {
            System.out.println("Username should not contain white space ' ' ");
        } else if (age < 17 || age > 120) {
            System.out.println("invalid age");
        } else if (!(validatePassword(password))) {
            return false;
        } else {
            System.out.println("Valid credentials entered");
            return true;
        }

        return false;
    }

    public boolean validatePassword(String Password) {
        final int MAX = 8;
        final int MIN_Uppercase = 2;
        final int MIN_Lowercase = 2;
        final int NUM_Digits = 2;
        final int Special = 2;
        int uppercaseCounter = 0;
        int lowercaseCounter = 0;
        int digitCounter = 0;
        int specialCounter = 0;

        for (int i = 0; i < password.length(); i++) {
            Character c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                uppercaseCounter++;
            } else if (Character.isLowerCase(c)) {
                lowercaseCounter++;
            } else if (Character.isDigit(c)) {
                digitCounter++;
            }
            if (c >= 33 && c <= 46 || c == 64) {
                specialCounter++;
            }
        }

        if (password.length() >= MAX && uppercaseCounter >= MIN_Uppercase
                && lowercaseCounter >= MIN_Lowercase && digitCounter >= NUM_Digits
                && specialCounter >= Special) {
            return true;
        } else {
            System.out.println("Your password does not contain the following");
            if (Password.length() < MAX) {
                System.out.println("Atleast 8 Characters");
            }
            if (lowercaseCounter < MIN_Lowercase) {
                System.out.println("Minimum lowercase letters");
            }
            if (uppercaseCounter < MIN_Uppercase) {
                System.out.println("Minimium uppercase letters");
            }
            if (digitCounter < NUM_Digits) {
                System.out.println("Minimum number of digits");
            }
            if (specialCounter < Special) {
                System.out.println("Atleast 3 special characters");
            }
            return false;
        }
    }

    private void saveAccount(Profile profile) {
        ProfileEditor profiles = ProfileEditor.getInstance();

        profiles.addProfile(profile);
    }

    // need to update this to work with csv file
    public boolean LogIn() {
        Scanner scanner;

        boolean loggedIn = false;
        ProfileEditor profiles = ProfileEditor.getInstance();
        String filename = profiles.getFileName(this);
        while (!(loggedIn)) {
            scanner = new Scanner(System.in);
            System.out.println("Enter your username");
            String username = scanner.nextLine();
            System.out.println("Enter your password");
            String password = scanner.nextLine();

            ArrayList<String[]> Users = profiles.readCsvFile(filename);

            for (String[] user : Users) {
                if (user[1].equals(username) && user[2].equals(password)) {
                    String firstName = user[3];
                    String lastName = user[4];
                    setProfile(username, password, firstName, lastName);
                    loggedIn = true;
                }
            }

            if (!(loggedIn)) {
                System.out.println("User not found");
            }

        }

        return true;
    }

    public void setProfile(String username, String password, String firstName, String lastName) {
        this.userName = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getPassword() {
        return this.password;
    }

    public int getAge() {
        return this.age;
    }

    public static void main(String[] args) {

    }
}
