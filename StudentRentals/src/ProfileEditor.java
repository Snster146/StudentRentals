import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProfileEditor {

    private static ProfileEditor instance;

    String studentsFileName = "studentProfiles.csv";
    String homeOwnersFileName = "homeOwnersProfiles.csv";
    private int homeOwnerID;
    private int studentID;
    private ProfileEditor() {
    }

    public static ProfileEditor getInstance() {
        if (instance == null) {
            instance = new ProfileEditor();
        }
        return instance;
    }

    public String getFileName(Profile profile) {
        if (profile.getClass().equals(HomeOwners.class)) {
            return homeOwnersFileName;
        } else {
            return studentsFileName;
        }
    }

    public void addProfile(Profile profile) {

        if (profile.getClass().equals(HomeOwners.class)) {
            writeToCsvFile(homeOwnersFileName, profile);

        } else {
            writeToCsvFile(studentsFileName, profile);
        }

        return;

    }

    private void writeToCsvFile(String fileName, Profile profile) {
        int id = getID(fileName);

        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName, true))) {
            pw.println(id + "," + profile.getUserName() + "," + profile.getPassword() + "," +
                    profile.getFirstName() + "," + profile.getLastName() +
                    "," + profile.getAge());
            pw.flush();
            System.out.println("Added User");
        } catch (IOException e) {
            System.out.println("Error writing to file");
            e.printStackTrace();
        }
    }

    public static ArrayList<String[]> readCsvFile(String fileName) {
        ArrayList<String[]> allUsers = new ArrayList<>();
        String[] entry;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {

                entry = line.split(",");
                allUsers.add(entry);
            }
            return (allUsers);

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("File could not be closed");
            e.printStackTrace();
        }
        return allUsers;

    }

    public static int getID(String fileName) {
        List<Integer> ids = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                int id = Integer.parseInt(values[0]);
                ids.add(id);
            }
        } catch (IOException e) {
            e.printStackTrace();

        }

        if (ids.isEmpty())

        {
            return 1;
        }
        return Collections.max(ids) + 1;
    }

    public static void main(String[] args) {

    }
}
