package src.management;
import src.model.section;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class sectionManager {
    private ArrayList<section> sectionList = new ArrayList<>();
    private HashMap<String, section> sectionMap = new HashMap<>();
    public section findSection(String id) {
        return sectionMap.get(id);
    }
    public ArrayList<section> getSectionList() {
        return new ArrayList<>(sectionList);
    }

    private Scanner input;

    public sectionManager(Scanner input) {
        this.input = input;
    }

    // Section Management Menu
    public void sectionMenu() {

        int choice;

        do {
            System.out.println("\n===== SECTION MANAGEMENT =====");
            System.out.println("1. Add Section");
            System.out.println("2. View All Sections");
            System.out.println("3. Search Section");
            System.out.println("4. Update Section");
            System.out.println("5. Delete Section");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1:
                        addSection();
                        break;

                    case 2:
                        viewAllSections();
                        break;

                    case 3:
                        searchSection();
                        break;

                    case 4:
                        updateSection();
                        break;

                    case 5:
                        deleteSection();
                        break;

                    case 6:
                        System.out.println("Exiting Section Management...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 6);
    }

    // 1. Add Section
    public void addSection() {

        try {
            System.out.print("Enter Section ID: ");
            String sectionId = input.nextLine().trim();

            if (sectionId.isEmpty()) {
                System.out.println("Section ID cannot be empty!");
                return;
            }

            if (sectionMap.containsKey(sectionId)) {
                System.out.println("Section ID already exists!");
                return;
            }

            System.out.print("Enter Program: ");
            String program = input.nextLine().trim();

            if (program.isEmpty()) {
                System.out.println("Program cannot be empty!");
                return;
            }

            System.out.print("Enter Semester: ");
            int semester = Integer.parseInt(input.nextLine());

            if (semester <= 0) {
                System.out.println("Semester must be greater than zero!");
                return;
            }

            System.out.print("Enter Student Strength: ");
            int studentStrength = Integer.parseInt(input.nextLine());

            if (studentStrength <= 0) {
                System.out.println("Student strength must be greater than zero!");
                return;
            }

            section newSection = new section(
                    sectionId, program, semester, studentStrength
            );

            sectionList.add(newSection);
            sectionMap.put(sectionId, newSection);

            System.out.println("Section added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input!");
        }
    }

    // 2. View All Sections
    private void viewAllSections() {

        if (sectionList.isEmpty()) {
            System.out.println("No sections available!");
            return;
        }

        for (section s : sectionList) {
            System.out.println("--------------------");
            s.displayDetails();
        }
    }

    // 3. Search Section
    private void searchSection() {

        System.out.print("Enter Section ID: ");
        String sectionId = input.nextLine().trim();

        section s = sectionMap.get(sectionId);

        if (s == null) {
            System.out.println("Section not found!");
        } else {
            System.out.println("Section found:");
            s.displayDetails();
        }
    }

    // 4. Update Section
    private void updateSection() {

        System.out.print("Enter Section ID to update: ");
        String sectionId = input.nextLine().trim();

        section s = sectionMap.get(sectionId);

        if (s == null) {
            System.out.println("Section not found!");
            return;
        }

        System.out.print("Enter New Program: ");
        String program = input.nextLine().trim();

        if (program.isEmpty()) {
            System.out.println("Program cannot be empty!");
            return;
        }

        try {
            System.out.print("Enter New Semester: ");
            int semester = Integer.parseInt(input.nextLine());

            if (semester <= 0) {
                System.out.println("Semester must be greater than zero!");
                return;
            }

            System.out.print("Enter New Student Strength: ");
            int studentStrength = Integer.parseInt(input.nextLine());

            if (studentStrength <= 0) {
                System.out.println("Student strength must be greater than zero!");
                return;
            }

            s.setProgram(program);
            s.setSemester(semester);
            s.setStudentStrength(studentStrength);

            System.out.println("Section updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input!");
        }
    }

    // 5. Delete Section
    private void deleteSection() {

        System.out.print("Enter Section ID to delete: ");
        String sectionId = input.nextLine().trim();

        section s = sectionMap.get(sectionId);

        if (s == null) {
            System.out.println("Section not found!");
            return;
        }

        sectionMap.remove(sectionId);
        sectionList.remove(s);

        System.out.println("Section deleted successfully!");
    }
    public void loadSectionRecords(ArrayList<section> records) {

        sectionList.clear();
        sectionMap.clear();

        for (section s : records) {

            sectionList.add(s);
            sectionMap.put(s.getSectionId(), s);
        }

        System.out.println("Section records added to manager!");
    }
}
