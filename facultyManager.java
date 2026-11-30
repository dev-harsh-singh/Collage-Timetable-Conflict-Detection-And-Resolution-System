package src.management;
import src.model.faculty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class facultyManager {
    private final Scanner input;

    public facultyManager(Scanner input) {
        this.input = input;
    }
    private ArrayList<faculty> facultyList = new ArrayList<>();
    private HashMap<Integer, faculty> facultyMap = new HashMap<>();
    public faculty findFaculty(int id) {
        return facultyMap.get(id);
    }
    public ArrayList<faculty> getFacultyList() {
        return new ArrayList<>(facultyList);
    }
    

    // Add Faculty
    public void addFaculty(){
        System.out.println("Enter Faculty Id :");
        int id = Integer.parseInt(input.nextLine().trim());

        if(facultyMap.containsKey(id)){
            System.out.println("Faculty ID already exists!");
            return;
        }

        System.out.println("Enter Faculty Name:");
        String name = input.nextLine();

        System.out.println("Enter Faculty Email:");
        String email = input.nextLine();

        System.out.println("Enter Department:");
        String department = input.nextLine();

        System.out.println("Enter Specialization:");
        String specialization = input.nextLine();

        faculty f = new faculty(id, name, email, department, specialization);

        facultyList.add(f);
        facultyMap.put(id, f);

        System.out.println("Faculty added sucessfully");
    }

    //View Faculty
    public void viewFaculty(){
        if (facultyList.isEmpty()) {
            System.out.println("No faculty records found!");
            return;
        }
        for (faculty f : facultyList) {
            System.out.println("------------------------");
            f.displayDetails();
        }
    }

    //Search Faculty
    public void searchFaculty() {

        System.out.println("Enter Faculty ID to search:");
        int id = Integer.parseInt(input.nextLine());

        faculty f = facultyMap.get(id);

        if (f == null) {
            System.out.println("Faculty not found!");
        } else {
            System.out.println("Faculty found:");
            f.displayDetails();
        }
    }
    //Update Faculty
    public void updateFaculty() {

        System.out.println("Enter Faculty ID to update:");
        int id = Integer.parseInt(input.nextLine());

        faculty f = facultyMap.get(id);

        if (f == null) {
            System.out.println("Faculty not found!");
            return;
        }

        System.out.println("Enter New Faculty Name:");
        String name = input.nextLine();

        System.out.println("Enter New Email:");
        String email = input.nextLine();

        System.out.println("Enter New Department:");
        String department = input.nextLine();

        System.out.println("Enter New Specialization:");
        String specialization = input.nextLine();

        f.setName(name);
        f.setEmail(email);
        f.setDepartment(department);
        f.setSpecialization(specialization);

        System.out.println("Faculty updated successfully!");
    }
    //Delete Faculty
    public void deleteFaculty() {

        System.out.println("Enter Faculty ID to delete:");
        int id = Integer.parseInt(input.nextLine());

        faculty f = facultyMap.get(id);

        if (f == null) {
            System.out.println("Faculty not found!");
            return;
        }

        facultyList.remove(f);
        facultyMap.remove(id);

        System.out.println("Faculty deleted successfully!");
    }

    public void loadFacultyRecords(ArrayList<faculty> records) {

        facultyList.clear();
        facultyMap.clear();

        for (faculty f : records) {

            facultyList.add(f);
            facultyMap.put(f.getPersonId(), f);
        }

        System.out.println("Faculty records added to manager!");
    }

    // Faculty Management Menu
    public void facultyMenu() {
        int choice = 0;
        do {
            System.out.println("\n===== FACULTY MANAGEMENT =====");
            System.out.println("1. Add Faculty");
            System.out.println("2. View All Faculty");
            System.out.println("3. Search Faculty");
            System.out.println("4. Update Faculty");
            System.out.println("5. Delete Faculty");
            System.out.println("6. Back to Main Menu");

            System.out.println("Enter your choice:");
            choice = Integer.parseInt(input.nextLine());
            switch (choice) {
                case 1:
                    addFaculty();
                    break;
                case 2:
                    viewFaculty();
                    break;
                case 3:
                    searchFaculty();
                    break;
                case 4:
                    updateFaculty();
                    break;
                case 5:
                    deleteFaculty();
                    break;
                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}
