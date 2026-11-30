package src.management;
import src.model.subject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class subjectManager {
    private ArrayList<subject> subjectList = new ArrayList<>();
    private HashMap<String, subject> subjectMap = new HashMap<>();
    public subject findSubject(String code) {
        return subjectMap.get(code);
    }
    public ArrayList<subject> getSubjectList() {
        return new ArrayList<>(subjectList);
    }

    private Scanner input;

    public subjectManager(Scanner input) {
        this.input = input;
    }

    // Subject Management Menu
    public void subjectMenu() {

        int choice;

        do {
            System.out.println("\n===== SUBJECT MANAGEMENT =====");
            System.out.println("1. Add Subject");
            System.out.println("2. View All Subjects");
            System.out.println("3. Search Subject");
            System.out.println("4. Update Subject");
            System.out.println("5. Delete Subject");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1:
                        addSubject();
                        break;

                    case 2:
                        viewAllSubjects();
                        break;

                    case 3:
                        searchSubject();
                        break;

                    case 4:
                        updateSubject();
                        break;

                    case 5:
                        deleteSubject();
                        break;

                    case 6:
                        System.out.println("Exiting Subject Management...");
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

    // 1. Add Subject
    public void addSubject() {

        try {
            System.out.print("Enter Subject Code: ");
            String subjectCode = input.nextLine().trim();

            if (subjectCode.isEmpty()) {
                System.out.println("Subject Code cannot be empty!");
                return;
            }

            if (subjectMap.containsKey(subjectCode)) {
                System.out.println("Subject Code already exists!");
                return;
            }

            System.out.print("Enter Subject Name: ");
            String subjectName = input.nextLine().trim();

            if (subjectName.isEmpty()) {
                System.out.println("Subject Name cannot be empty!");
                return;
            }

            System.out.print("Enter Credits: ");
            int credits = Integer.parseInt(input.nextLine());

            if (credits <= 0) {
                System.out.println("Credits must be greater than zero!");
                return;
            }

            subject newSubject =
                    new subject(subjectCode, subjectName, credits);

            subjectList.add(newSubject);
            subjectMap.put(subjectCode, newSubject);

            System.out.println("Subject added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Credits must be a valid number!");
        }
    }

    // 2. View All Subjects
    private void viewAllSubjects() {

        if (subjectList.isEmpty()) {
            System.out.println("No subjects available!");
            return;
        }

        for (subject s : subjectList) {
            System.out.println("--------------------");
            s.displayDetails();
        }
    }

    // 3. Search Subject
    private void searchSubject() {

        System.out.print("Enter Subject Code: ");
        String subjectCode = input.nextLine().trim();

        subject s = subjectMap.get(subjectCode);

        if (s == null) {
            System.out.println("Subject not found!");
        } else {
            System.out.println("Subject found:");
            s.displayDetails();
        }
    }

    // 4. Update Subject
    private void updateSubject() {

        System.out.print("Enter Subject Code to update: ");
        String subjectCode = input.nextLine().trim();

        subject s = subjectMap.get(subjectCode);

        if (s == null) {
            System.out.println("Subject not found!");
            return;
        }

        System.out.print("Enter New Subject Name: ");
        String subjectName = input.nextLine().trim();

        if (subjectName.isEmpty()) {
            System.out.println("Subject Name cannot be empty!");
            return;
        }

        try {
            System.out.print("Enter New Credits: ");
            int credits = Integer.parseInt(input.nextLine());

            if (credits <= 0) {
                System.out.println("Credits must be greater than zero!");
                return;
            }

            s.setSubjectName(subjectName);
            s.setCredits(credits);

            System.out.println("Subject updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Credits must be a valid number!");
        }
    }

    // 5. Delete Subject
    private void deleteSubject() {

        System.out.print("Enter Subject Code to delete: ");
        String subjectCode = input.nextLine().trim();

        subject s = subjectMap.get(subjectCode);

        if (s == null) {
            System.out.println("Subject not found!");
            return;
        }

        subjectMap.remove(subjectCode);
        subjectList.remove(s);

        System.out.println("Subject deleted successfully!");
    }
    public void loadSubjectRecords(ArrayList<subject> records) {

        subjectList.clear();
        subjectMap.clear();

        for (subject s : records) {

            subjectList.add(s);
            subjectMap.put(s.getSubjectCode(), s);
        }

        System.out.println("Subject records added to manager!");
    }
}
