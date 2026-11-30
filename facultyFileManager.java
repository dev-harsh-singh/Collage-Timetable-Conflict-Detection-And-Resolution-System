package src.fileHandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import src.model.faculty;

import src.model.faculty;
public class facultyFileManager {
    private final String fileName = "faculty.txt";

    public void saveFaculty(ArrayList<faculty> facultyList) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (faculty f : facultyList) {

                writer.write(
                        f.getPersonId() + "," +
                                f.getName() + "," +
                                f.getEmail() + "," +
                                f.getDepartment() + "," +
                                f.getSpecialization()
                );

                writer.newLine();
            }

            System.out.println("Faculty records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving faculty: " + e.getMessage());
        }
    }

    public ArrayList<faculty> loadFaculty() {

        ArrayList<faculty> loadedFaculty = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String email = data[2];
                String department = data[3];
                String specialization = data[4];

                faculty f = new faculty(
                        id, name, email, department, specialization
                );

                loadedFaculty.add(f);
            }

            System.out.println("Faculty records loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading faculty: " + e.getMessage());
        }

        return loadedFaculty;
    }

}
