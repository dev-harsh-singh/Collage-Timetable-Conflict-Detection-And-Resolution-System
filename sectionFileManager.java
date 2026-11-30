package src.fileHandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import src.model.section;
import java.io.BufferedReader;
import java.io.FileReader;

public class sectionFileManager {
    private final String fileName = "section.txt";

    public void saveSections(ArrayList<section> sectionList) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (section s : sectionList) {

                writer.write(
                        s.getSectionId() + "," +
                                s.getProgram() + "," +
                                s.getSemester() + "," +
                                s.getStudentStrength()
                );

                writer.newLine();
            }

            System.out.println("Section records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving sections: " + e.getMessage());
        }
    }

    public ArrayList<section> loadSections() {

        ArrayList<section> loadedSections = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String sectionId = data[0];
                String program = data[1];
                int semester = Integer.parseInt(data[2]);
                int studentStrength = Integer.parseInt(data[3]);

                section s = new section(
                        sectionId, program, semester, studentStrength
                );

                loadedSections.add(s);
            }

            System.out.println("Section records loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading sections: " + e.getMessage());
        }

        return loadedSections;
    }
}
