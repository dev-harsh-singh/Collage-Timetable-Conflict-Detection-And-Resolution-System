package src;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.DayOfWeek;
import src.fileHandling.facultyFileManager;
import src.fileHandling.timeTableFileManager;
import src.management.*;
import src.model.*;
import src.fileHandling.roomFileManager;
import src.fileHandling.subjectFileManager;
import src.fileHandling.sectionFileManager;
import src.fileHandling.timeSlotFileManager;
public class fileHandlingTest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Creating manager objects
        facultyManager fm = new facultyManager(input);
        roomManager rm = new roomManager(input);
        subjectManager sm = new subjectManager(input);
        sectionManager sem = new sectionManager(input);
        timeSlotManager tm = new timeSlotManager(input);

        // Creating master records
        System.out.println("===== CREATE MASTER RECORDS =====");

        fm.addFaculty();
        rm.addRoom();
        sm.addSubject();
        sem.addSection();
        tm.addTimeSlot();
        // Faculty File Handling Test
        facultyFileManager facultyFile = new facultyFileManager();
// Save faculty records
        facultyFile.saveFaculty(new ArrayList<>(fm.getFacultyList()));
// Clear existing faculty records
        fm.loadFacultyRecords(new ArrayList<>());
// Load faculty records from file
        ArrayList<faculty> loadedFaculty = facultyFile.loadFaculty();
// Restore faculty records
        fm.loadFacultyRecords(loadedFaculty);
// Search restored faculty
        faculty found = fm.findFaculty(101);
        if (found != null) {
            System.out.println("Faculty successfully restored!");
            found.displayDetails();
        } else {
            System.out.println("Faculty restoration failed!");
        }

        roomFileManager roomFile = new roomFileManager();
// Save room records
        roomFile.saveRooms(rm.getRoomList());
// Clear existing room records
        rm.loadRoomRecords(new ArrayList<>());
// Load room records from file
        ArrayList<room> loadedRooms = roomFile.loadRooms();
// Restore room records
        rm.loadRoomRecords(loadedRooms);
// Verify restored room
        room restoredRoom = rm.findRoom(1);
        if (restoredRoom != null) {
            System.out.println("Room successfully restored!");
            restoredRoom.displayDetails();
        } else {
            System.out.println("Room restoration failed!");
        }

        // Subject File Handling Test

        subjectFileManager subjectFile = new subjectFileManager();
// Save subject records
        subjectFile.saveSubjects(sm.getSubjectList());
// Clear existing subject records
        sm.loadSubjectRecords(new ArrayList<>());
// Load subject records from file
        ArrayList<subject> loadedSubjects = subjectFile.loadSubjects();
// Restore subject records
        sm.loadSubjectRecords(loadedSubjects);
// Verify restored subject
        subject restoredSubject = sm.findSubject("m564");
        if (restoredSubject != null) {
            System.out.println("Subject successfully restored!");
            restoredSubject.displayDetails();
        } else {
            System.out.println("Subject restoration failed!");
        }

        // Section File Handling Test
        sectionFileManager sectionFile = new sectionFileManager();
// Save section records
        sectionFile.saveSections(sem.getSectionList());
// Clear existing section records
        sem.loadSectionRecords(new ArrayList<>());
// Load section records from file
        ArrayList<section> loadedSections = sectionFile.loadSections();
// Restore section records
        sem.loadSectionRecords(loadedSections);
// Verify restored section
        section restoredSection = sem.findSection("123");
        if (restoredSection != null) {
            System.out.println("Section successfully restored!");
            restoredSection.displayDetails();
        } else {
            System.out.println("Section restoration failed!");
        }

        // TimeSlot File Handling Test
        timeSlotFileManager timeSlotFile = new timeSlotFileManager();
// Save TimeSlot records
        timeSlotFile.saveTimeSlots(tm.getAllTimeSlots());
// Clear existing TimeSlot records
        tm.loadTimeSlotRecords(new ArrayList<>());
// Load TimeSlot records from file
        ArrayList<timeSlot> loadedTimeSlots = timeSlotFile.loadTimeSlots();
// Restore TimeSlot records
        tm.loadTimeSlotRecords(loadedTimeSlots);
// Verify restored TimeSlot
        timeSlot restoredTimeSlot = tm.findTimeSlot(1);
        if (restoredTimeSlot != null) {
            System.out.println("TimeSlot successfully restored!");
            System.out.println("Start Time: " + restoredTimeSlot.getStartTime());
            System.out.println("End Time: " + restoredTimeSlot.getEndTime());
        } else {
            System.out.println("TimeSlot restoration failed!");
        }


        // Retrieving created objects
        faculty f = fm.findFaculty(1);
        room r = rm.findRoom(101);
        subject s = sm.findSubject("JAVA");
        section sec = sem.findSection("MCA1");
        timeSlot slot = tm.findTimeSlot(1);



        // Checking whether records exist
        if (f == null || r == null || s == null ||
                sec == null || slot == null) {

            System.out.println("Required records not found!");
            input.close();
            return;
        }

        // Creating timetable entry
        timeTableEntry entry = new timeTableEntry(
                "E_TEST",
                f,
                r,
                s,
                sec,
                DayOfWeek.MONDAY,
                slot
        );

        // Adding entry to ArrayList
        ArrayList<timeTableEntry> entries = new ArrayList<>();
        entries.add(entry);

        // Saving entries
        timeTableFileManager fileManager =
                new timeTableFileManager();

        fileManager.saveEntries(entries);
        // Simulate an empty timetable after restarting
        entries.clear();

        System.out.println("Original entries cleared!");

        // Loading entries
        ArrayList<timeTableEntry> loadedEntries =
                fileManager.loadEntries(fm, rm, sm, sem, tm);

        // Displaying result
        System.out.println("\n===== LOADED ENTRIES =====");

        System.out.println("Total Entries: " + loadedEntries.size());

        for (timeTableEntry e : loadedEntries) {
            System.out.println("Entry ID: " + e.getEntryId());
            System.out.println("Faculty: " + e.getFaculty().getName());
            System.out.println("Room: " + e.getRoom().getRoomId());
            System.out.println("Subject: " + e.getSubject().getSubjectName());
            System.out.println("Section: " + e.getSection().getSectionId());
            System.out.println("Day: " + e.getDay());
        }

        input.close();
    }
}
