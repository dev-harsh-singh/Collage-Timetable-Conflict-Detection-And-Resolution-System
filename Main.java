package src;
import java.util.Scanner;
import src.management.facultyManager;
import src.management.roomManager;
import src.management.subjectManager;
import src.management.sectionManager;
import src.management.timeTableEntryManager;
import src.management.timeSlotManager;
import src.fileHandling.facultyFileManager;
import src.fileHandling.roomFileManager;
import src.fileHandling.subjectFileManager;
import src.fileHandling.sectionFileManager;
import src.fileHandling.timeSlotFileManager;
import src.fileHandling.timeTableFileManager;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        facultyManager facultyManager = new facultyManager(input);
        roomManager roomManager = new roomManager(input);
        subjectManager subjectManager = new subjectManager(input);
        sectionManager sectionManager = new sectionManager(input);
        timeSlotManager timeSlotManager = new timeSlotManager(input);

        facultyFileManager facultyFile = new facultyFileManager();
        roomFileManager roomFile = new roomFileManager();
        subjectFileManager subjectFile = new subjectFileManager();
        sectionFileManager sectionFile = new sectionFileManager();
        timeSlotFileManager timeSlotFile = new timeSlotFileManager();

        facultyManager.loadFacultyRecords(facultyFile.loadFaculty());
        roomManager.loadRoomRecords(roomFile.loadRooms());
        subjectManager.loadSubjectRecords(subjectFile.loadSubjects());
        sectionManager.loadSectionRecords(sectionFile.loadSections());
        timeSlotManager.loadTimeSlotRecords(timeSlotFile.loadTimeSlots());

        timeTableEntryManager entryManager =
                new timeTableEntryManager(
                        input,
                        facultyManager,
                        roomManager,
                        subjectManager,
                        sectionManager,
                        timeSlotManager
                );

        timeTableFileManager timeTableFile = new timeTableFileManager();

    // Loading timetable entries
        entryManager.loadEntryRecords(
                timeTableFile.loadEntries(
                        facultyManager,
                        roomManager,
                        subjectManager,
                        sectionManager,
                        timeSlotManager
                )
        );

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n===== COLLEGE TIMETABLE SYSTEM =====");
            System.out.println("1. Faculty Management");
            System.out.println("2. Room Management");
            System.out.println("3. Subject Management");
            System.out.println("4. Section Management");
            System.out.println("5. TimeSlot Management");
            System.out.println("6. Timetable Entry Management");
            System.out.println("7. Exit Application");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());
                switch (choice) {
                    case 1:
                        facultyManager.facultyMenu();
                        break;
                    case 2:
                        roomManager.roomMenu();
                        break;
                    case 3:
                        subjectManager.subjectMenu();
                        break;
                    case 4:
                        sectionManager.sectionMenu();
                        break;
                    case 5:
                        timeSlotManager.timeSlotMenu();
                        break;
                    case 6:
                        entryManager.entryMenu();
                        break;
                    case 7:
                        System.out.println("Thank you for using the system!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
        // Saving all records before closing the application

        facultyFile.saveFaculty(facultyManager.getFacultyList());
        roomFile.saveRooms(roomManager.getRoomList());
        subjectFile.saveSubjects(subjectManager.getSubjectList());
        sectionFile.saveSections(sectionManager.getSectionList());
        timeSlotFile.saveTimeSlots(timeSlotManager.getAllTimeSlots());
        timeTableFile.saveEntries(entryManager.getAllEntries());
        System.out.println("All records saved successfully!");

        input.close();
    }
}