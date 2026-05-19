import java.util.Scanner;

public class UserLogin {

    public static void menu() {
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {

            System.out.println("Would you like to Create an Account (Y/N) ? ");
            input = scanner.nextLine();

            if (input.toUpperCase().equals("Y")) {
                System.out.println("Are you a HomeOwner (Y/N)");
                input = scanner.nextLine();
                ProfileEditor profiles = ProfileEditor.getInstance();
                // validation if user didnt enter y for yes or n for no
                if (!(input.toUpperCase().equals("Y")) && !(input.toUpperCase().equals("N"))) {
                    System.out.println("Must input either Y for yes or N for No");
                    // go to top of while loop
                    continue;
                }
                // if the user choose to create a home owner account
                if (input.toUpperCase().equals("Y")) {
                    // create a new HomeOwners onject
                    HomeOwners profile = new HomeOwners();
                    // call method to create account
                    profile.createAccount();
                    // if user chose not to create a home owner account, implied that they create a
                    // student account
                } else {
                    // create new Students object
                    Students profile = new Students();
                    profile.createAccount();

                }
            } else {

                System.out.println("Would you like to login (Y/N) ");
                input = scanner.nextLine();
                // validation if user didnt enter y for yes or n for no
                if (!(input.toUpperCase().equals("Y")) && !(input.toUpperCase().equals("N"))) {
                    System.out.println("Must enter either Y for yes or N for No");
                    // go to top of while loop user must reenter data
                    continue;
                }
                if (input.toUpperCase().equals("Y")) {
                    System.out.println("Are you a homeowner (Y/N ) ");
                    input = scanner.nextLine();
                    // if user entered y implying they are logging in as a home owner
                    if (input.toUpperCase().equals("Y")) {
                        HomeOwners profile = new HomeOwners();
                        // call HomeOwner class log in memthod and HomePage method
                        profile.LogIn();
                        profile.HomePage();
                        continue;
                        // if user typed n implying they wish to create a student accoung
                    } else if (input.toUpperCase().equals("N")) {
                        // create new instance of student class
                        Students profile = new Students();
                        profile.LogIn();
                        profile.HomePage();

                    } else {
                        System.out.println("Must enter either Y for yes or N for No");
                        continue;
                    }
                } else {
                    // user doesnt want to log in
                }

            }
        }
    }
}
