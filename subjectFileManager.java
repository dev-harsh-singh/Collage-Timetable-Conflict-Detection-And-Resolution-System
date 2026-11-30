package src.fileHandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import src.model.subject;
import java.io.BufferedReader;
import java.io.FileReader;
public class subjectFileManager {
    private final String fileName = "subject.txt";

    public void saveSubjects(ArrayList<subject> subjectList) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (subject s : subjectList) {

                writer.write(
                        s.getSubjectCode() + "," +
                                s.getSubjectName() + "," +
                                s.getCredits()
                );

                writer.newLine();
            }

            System.out.println("Subject records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving subjects: " + e.getMessage());
        }
    }

    public ArrayList<subject> loadSubjects() {

        ArrayList<subject> loadedSubjects = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String subjectCode = data[0];
                String subjectName = data[1];
                int credits = Integer.parseInt(data[2]);

                subject s = new subject(subjectCode, subjectName, credits);

                loadedSubjects.add(s);
            }

            System.out.println("Subject records loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading subjects: " + e.getMessage());
        }

        return loadedSubjects;
    }
}
