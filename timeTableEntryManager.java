package src.management;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.time.DayOfWeek;
import java.util.Collections;
import java.util.Comparator;
import src.model.timeTableEntry;
import src.model.faculty;
import src.model.room;
import src.model.subject;
import src.model.section;
import src.model.timeSlot;
import java.time.Duration;
import java.time.LocalTime;
public class timeTableEntryManager {
    private ArrayList<timeTableEntry> entryList;
    private HashMap<String, timeTableEntry> entryMap;

    private Scanner input;

    private facultyManager facultyManager;
    private roomManager roomManager;
    private subjectManager subjectManager;
    private sectionManager sectionManager;
    private timeSlotManager timeSlotManager;

    public timeTableEntryManager(
            Scanner input,
            facultyManager facultyManager,
            roomManager roomManager,
            subjectManager subjectManager,
            sectionManager sectionManager,
            timeSlotManager timeSlotManager) {

        this.input = input;

        this.facultyManager = facultyManager;
        this.roomManager = roomManager;
        this.subjectManager = subjectManager;
        this.sectionManager = sectionManager;
        this.timeSlotManager = timeSlotManager;

        entryList = new ArrayList<>();
        entryMap = new HashMap<>();
    }

    public void addEntry() {

        System.out.println("\n===== ADD TIMETABLE ENTRY =====");

        System.out.print("Enter Entry ID: ");
        String entryId = input.nextLine();

        if (entryMap.containsKey(entryId)) {
            System.out.println("Entry ID already exists!");
            return;
        }

        System.out.print("Enter Faculty ID: ");
        int facultyId = Integer.parseInt(input.nextLine());

        System.out.print("Enter Room ID: ");
        int roomId = Integer.parseInt(input.nextLine());

        System.out.print("Enter Subject Code: ");
        String subjectCode = input.nextLine();

        System.out.print("Enter Section ID: ");
        String sectionId = input.nextLine();

        System.out.print("Enter Day (MONDAY, TUESDAY, etc.): ");
        String dayInput = input.nextLine();

        System.out.print("Enter TimeSlot ID: ");
        int timeSlotId = Integer.parseInt(input.nextLine());

        // Retrieve existing objects from managers
        faculty selectedFaculty = facultyManager.findFaculty(facultyId);
        room selectedRoom = roomManager.findRoom(roomId);
        subject selectedSubject = subjectManager.findSubject(subjectCode);
        section selectedSection = sectionManager.findSection(sectionId);
        timeSlot selectedTimeSlot = timeSlotManager.findTimeSlot(timeSlotId);

        // Check whether all records exist
        if (selectedFaculty == null ||
                selectedRoom == null ||
                selectedSubject == null ||
                selectedSection == null ||
                selectedTimeSlot == null) {

            System.out.println("Error: One or more records do not exist!");
            return;
        }

        try {

            DayOfWeek day = DayOfWeek.valueOf(
                    dayInput.trim().toUpperCase()
            );

            timeTableEntry entry = new timeTableEntry(
                    entryId,
                    selectedFaculty,
                    selectedRoom,
                    selectedSubject,
                    selectedSection,
                    day,
                    selectedTimeSlot
            );

            ArrayList<String> conflicts = detectConflicts(entry);

            if (!conflicts.isEmpty()) {

                for (String conflict : conflicts) {
                    System.out.println(conflict);
                }

                System.out.println("Cannot add entry due to timetable conflict!");
                suggestAlternativeSlots(entry);
                return;
            }

            entryList.add(entry);
            entryMap.put(entryId, entry);

            System.out.println("Timetable Entry Added Successfully!");

            System.out.println("Timetable Entry Added Successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid day entered!");
        }
    }

    private boolean checkConflict(timeTableEntry newEntry) {

        for (timeTableEntry existingEntry : entryList) {

            // Check whether both entries are on the same day
            if (existingEntry.getDay() == newEntry.getDay()) {

                // Check time overlap
                if (existingEntry.getTimeSlot().overlaps(
                        newEntry.getTimeSlot())) {

                    // Faculty conflict
                    if (existingEntry.getFaculty() == newEntry.getFaculty()) {
                        System.out.println("Faculty Conflict Detected!");
                        return true;
                    }

                    // Room conflict
                    if (existingEntry.getRoom() == newEntry.getRoom()) {
                        System.out.println("Room Conflict Detected!");
                        return true;
                    }

                    // Section conflict
                    if (existingEntry.getSection() == newEntry.getSection()) {
                        System.out.println("Section Conflict Detected!");
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private ArrayList<String> detectConflicts(timeTableEntry newEntry) {

        ArrayList<String> conflicts = new ArrayList<>();

        for (timeTableEntry existingEntry : entryList) {

            if (existingEntry.getDay() == newEntry.getDay()) {

                if (existingEntry.getTimeSlot().overlaps(newEntry.getTimeSlot())) {

                    if (existingEntry.getFaculty() == newEntry.getFaculty()) {
                        conflicts.add("Faculty Conflict with Entry ID: "
                                + existingEntry.getEntryId());
                    }

                    if (existingEntry.getRoom() == newEntry.getRoom()) {
                        conflicts.add("Room Conflict with Entry ID: "
                                + existingEntry.getEntryId());
                    }

                    if (existingEntry.getSection() == newEntry.getSection()) {
                        conflicts.add("Section Conflict with Entry ID: "
                                + existingEntry.getEntryId());
                    }
                }
            }
        }

        return conflicts;
    }

    public void suggestAlternativeSlots(timeTableEntry requestedEntry) {
        ArrayList<timeSlot> availableSlots =
                timeSlotManager.getAllTimeSlots();
        boolean found = false;
        System.out.println("\n===== ALTERNATIVE TIME SLOT SUGGESTIONS =====");
        for (DayOfWeek day : DayOfWeek.values()) {
            for (timeSlot slot : availableSlots) {
                timeTableEntry alternativeEntry = new timeTableEntry(
                        requestedEntry.getEntryId(),
                        requestedEntry.getFaculty(),
                        requestedEntry.getRoom(),
                        requestedEntry.getSubject(),
                        requestedEntry.getSection(),
                        day,
                        slot
                );
                ArrayList<String> conflicts =
                        detectConflicts(alternativeEntry);
                if (conflicts.isEmpty()) {
                    System.out.println(
                            "Day: " + day +
                                    " | Time: " + slot.getStartTime() +
                                    " - " + slot.getEndTime()
                    );

                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No alternative conflict-free slots found.");
        }
    }


    public void viewEntries() {

        System.out.println("\n===== COMPLETE TIMETABLE =====");

        if (entryList.isEmpty()) {
            System.out.println("No timetable entries found!");
            return;
        }

        for (timeTableEntry entry : entryList) {

            System.out.println("\n----------------------------");

            System.out.println("Entry ID: " + entry.getEntryId());
            System.out.println("Faculty: " + entry.getFaculty().getName());
            System.out.println("Room ID: " + entry.getRoom().getRoomId());
            System.out.println("Subject: " + entry.getSubject().getSubjectName());
            System.out.println("Section ID: " + entry.getSection().getSectionId());
            System.out.println("Day: " + entry.getDay());

            System.out.println("Time: "
                    + entry.getTimeSlot().getStartTime()
                    + " - "
                    + entry.getTimeSlot().getEndTime());
        }

        System.out.println("\n----------------------------");
    }

    public void deleteEntry() {

        System.out.println("\n===== DELETE TIMETABLE ENTRY =====");

        System.out.print("Enter Entry ID to delete: ");
        String entryId = input.nextLine();

        // Check whether entry exists
        if (!entryMap.containsKey(entryId)) {

            System.out.println("Timetable Entry not found!");
            return;

        }

        // Retrieve entry from HashMap
        timeTableEntry entry = entryMap.get(entryId);

        // Remove from both collections
        entryMap.remove(entryId);
        entryList.remove(entry);

        System.out.println("Timetable Entry Deleted Successfully!");
    }

    public void updateEntry() {

        System.out.println("\n===== UPDATE TIMETABLE ENTRY =====");

        System.out.print("Enter Entry ID to update: ");
        String entryId = input.nextLine();

        timeTableEntry oldEntry = entryMap.get(entryId);

        if (oldEntry == null) {
            System.out.println("Timetable Entry not found!");
            return;
        }

        System.out.print("Enter new Faculty ID: ");
        int facultyId = Integer.parseInt(input.nextLine());

        System.out.print("Enter new Room ID: ");
        int roomId = Integer.parseInt(input.nextLine());

        System.out.print("Enter new Subject Code: ");
        String subjectCode = input.nextLine();

        System.out.print("Enter new Section ID: ");
        String sectionId = input.nextLine();

        System.out.print("Enter new Day: ");
        String dayInput = input.nextLine();

        System.out.print("Enter new TimeSlot ID: ");
        int timeSlotId = Integer.parseInt(input.nextLine());

        faculty selectedFaculty = facultyManager.findFaculty(facultyId);
        room selectedRoom = roomManager.findRoom(roomId);
        subject selectedSubject = subjectManager.findSubject(subjectCode);
        section selectedSection = sectionManager.findSection(sectionId);
        timeSlot selectedTimeSlot = timeSlotManager.findTimeSlot(timeSlotId);

        if (selectedFaculty == null ||
                selectedRoom == null ||
                selectedSubject == null ||
                selectedSection == null ||
                selectedTimeSlot == null) {

            System.out.println("One or more records do not exist!");
            return;
        }

        try {

            DayOfWeek day = DayOfWeek.valueOf(
                    dayInput.trim().toUpperCase()
            );

            timeTableEntry updatedEntry = new timeTableEntry(
                    entryId,
                    selectedFaculty,
                    selectedRoom,
                    selectedSubject,
                    selectedSection,
                    day,
                    selectedTimeSlot
            );

            // Temporarily remove old entry before conflict checking
            entryList.remove(oldEntry);
            entryMap.remove(entryId);

            ArrayList<String> conflicts = detectConflicts(updatedEntry);

            if (!conflicts.isEmpty()) {

                for (String conflict : conflicts) {
                    System.out.println(conflict);
                }

                System.out.println("Cannot update entry due to timetable conflicts!");
                suggestAlternativeSlots(updatedEntry);

                entryList.add(oldEntry);
                entryMap.put(entryId, oldEntry);

                return;
            }

            entryList.add(updatedEntry);
            entryMap.put(entryId, updatedEntry);

            System.out.println("Timetable Entry Updated Successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid day entered!");
        }
    }


    public void viewTimetableByDay() {

        System.out.println("\n===== VIEW TIMETABLE BY DAY =====");
        System.out.print("Enter Day (MONDAY, TUESDAY, etc.): ");

        try {
            DayOfWeek selectedDay = DayOfWeek.valueOf(
                    input.nextLine().trim().toUpperCase()
            );

            ArrayList<timeTableEntry> dailyEntries = new ArrayList<>();

            for (timeTableEntry entry : entryList) {
                if (entry.getDay() == selectedDay) {
                    dailyEntries.add(entry);
                }
            }

            if (dailyEntries.isEmpty()) {
                System.out.println("No timetable entries found for this day!");
                return;
            }

            Collections.sort(
                    dailyEntries,
                    Comparator.comparing(
                            entry -> entry.getTimeSlot().getStartTime()
                    )
            );

            System.out.println("\n===== " + selectedDay + " TIMETABLE =====");

            for (timeTableEntry entry : dailyEntries) {

                System.out.println("\n----------------------------");
                System.out.println("Entry ID: " + entry.getEntryId());
                System.out.println("Subject: " + entry.getSubject().getSubjectName());
                System.out.println("Faculty: " + entry.getFaculty().getName());
                System.out.println("Section: " + entry.getSection().getSectionId());
                System.out.println("Room: " + entry.getRoom().getRoomId());
                System.out.println("Time: "
                        + entry.getTimeSlot().getStartTime()
                        + " - "
                        + entry.getTimeSlot().getEndTime());
            }

            System.out.println("\nTotal Classes: " + dailyEntries.size());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid day entered!");
        }
    }


    public void viewTimetableByFaculty() {

        System.out.println("\n===== VIEW TIMETABLE BY FACULTY =====");
        System.out.print("Enter Faculty ID: ");

        int facultyId = Integer.parseInt(input.nextLine());

        ArrayList<timeTableEntry> facultyEntries = new ArrayList<>();

        for (timeTableEntry entry : entryList) {

            if (entry.getFaculty().getPersonId() == facultyId) {
                facultyEntries.add(entry);
            }
        }

        if (facultyEntries.isEmpty()) {
            System.out.println("No timetable entries found for this faculty!");
            return;
        }

        Collections.sort(
                facultyEntries,
                Comparator.comparing(timeTableEntry::getDay)
                        .thenComparing(entry -> entry.getTimeSlot().getStartTime())
        );

        System.out.println("\n===== FACULTY TIMETABLE =====");

        for (timeTableEntry entry : facultyEntries) {

            System.out.println("\n----------------------------");
            System.out.println("Day: " + entry.getDay());
            System.out.println("Entry ID: " + entry.getEntryId());
            System.out.println("Faculty: " + entry.getFaculty().getName());
            System.out.println("Subject: " + entry.getSubject().getSubjectName());
            System.out.println("Section: " + entry.getSection().getSectionId());
            System.out.println("Room: " + entry.getRoom().getRoomId());
            System.out.println("Time: " + entry.getTimeSlot().getStartTime()
                    + " - " + entry.getTimeSlot().getEndTime());
        }

        System.out.println("\n----------------------------");
    }


    public void viewTimetableBySection() {

        System.out.println("\n===== VIEW TIMETABLE BY SECTION =====");

        System.out.print("Enter Section ID: ");
        String sectionId = input.nextLine();

        ArrayList<timeTableEntry> sectionEntries = new ArrayList<>();

        // Find all entries belonging to this section
        for (timeTableEntry entry : entryList) {

            if (entry.getSection().getSectionId().equalsIgnoreCase(sectionId)) {
                sectionEntries.add(entry);
            }
        }

        if (sectionEntries.isEmpty()) {
            System.out.println("No timetable entries found for this section!");
            return;
        }

        // Sort by day and starting time
        Collections.sort(
                sectionEntries,
                Comparator.comparing(timeTableEntry::getDay)
                        .thenComparing(
                                entry -> entry.getTimeSlot().getStartTime()
                        )
        );

        System.out.println("\n===== SECTION TIMETABLE =====");

        for (timeTableEntry entry : sectionEntries) {

            System.out.println("\n----------------------------");

            System.out.println("Day: " + entry.getDay());
            System.out.println("Entry ID: " + entry.getEntryId());
            System.out.println("Subject: " + entry.getSubject().getSubjectName());
            System.out.println("Faculty: " + entry.getFaculty().getName());
            System.out.println("Room ID: " + entry.getRoom().getRoomId());

            System.out.println("Time: "
                    + entry.getTimeSlot().getStartTime()
                    + " - "
                    + entry.getTimeSlot().getEndTime());
        }

        System.out.println("\n----------------------------");
    }


    public void generateCompleteTimetableReport() {

        System.out.println("\n========== COMPLETE TIMETABLE REPORT ==========");

        if (entryList.isEmpty()) {
            System.out.println("No timetable entries available!");
            return;
        }

        ArrayList<timeTableEntry> sortedEntries =
                new ArrayList<>(entryList);

        Collections.sort(
                sortedEntries,
                Comparator.comparing(timeTableEntry::getDay)
                        .thenComparing(entry ->
                                entry.getTimeSlot().getStartTime())
        );

        DayOfWeek currentDay = null;

        for (timeTableEntry entry : sortedEntries) {

            if (currentDay != entry.getDay()) {
                currentDay = entry.getDay();

                System.out.println("\n========== " + currentDay + " ==========");
            }

            System.out.println("-----------------------------------");
            System.out.println("Entry ID: " + entry.getEntryId());
            System.out.println("Subject: " + entry.getSubject().getSubjectName());
            System.out.println("Faculty: " + entry.getFaculty().getName());
            System.out.println("Section: " + entry.getSection().getSectionId());
            System.out.println("Room: " + entry.getRoom().getRoomId());
            System.out.println("Time: " +
                    entry.getTimeSlot().getStartTime() + " - " +
                    entry.getTimeSlot().getEndTime());
        }

        System.out.println("\nTotal Timetable Entries: " + sortedEntries.size());
        System.out.println("========== END OF REPORT ==========");
    }


    public void generateConflictReport() {

        System.out.println("\n========== TIMETABLE CONFLICT REPORT ==========");

        int conflictCount = 0;

        for (int i = 0; i < entryList.size(); i++) {

            timeTableEntry firstEntry = entryList.get(i);

            for (int j = i + 1; j < entryList.size(); j++) {

                timeTableEntry secondEntry = entryList.get(j);

                // Check whether both entries are on the same day
                if (firstEntry.getDay() == secondEntry.getDay()) {

                    // Check whether their time slots overlap
                    if (firstEntry.getTimeSlot().overlaps(
                            secondEntry.getTimeSlot())) {

                        boolean facultyConflict =
                                firstEntry.getFaculty().getPersonId()
                                        == secondEntry.getFaculty().getPersonId();

                        boolean roomConflict =
                                firstEntry.getRoom().getRoomId()
                                        == secondEntry.getRoom().getRoomId();

                        boolean sectionConflict =
                                firstEntry.getSection().getSectionId()
                                        .equalsIgnoreCase(
                                                secondEntry.getSection().getSectionId());

                        if (facultyConflict || roomConflict || sectionConflict) {

                            conflictCount++;

                            System.out.println("\n-----------------------------------");
                            System.out.println("Conflict Found!");
                            System.out.println("Entry 1: " + firstEntry.getEntryId());
                            System.out.println("Entry 2: " + secondEntry.getEntryId());
                            System.out.println("Day: " + firstEntry.getDay());

                            System.out.println("Entry 1 Time: "
                                    + firstEntry.getTimeSlot().getStartTime()
                                    + " - "
                                    + firstEntry.getTimeSlot().getEndTime());

                            System.out.println("Entry 2 Time: "
                                    + secondEntry.getTimeSlot().getStartTime()
                                    + " - "
                                    + secondEntry.getTimeSlot().getEndTime());

                            if (facultyConflict) {
                                System.out.println("Faculty Conflict Detected!");
                            }

                            if (roomConflict) {
                                System.out.println("Room Conflict Detected!");
                            }

                            if (sectionConflict) {
                                System.out.println("Section Conflict Detected!");
                            }
                        }
                    }
                }
            }
        }

        if (conflictCount == 0) {
            System.out.println("No timetable conflicts found!");
        }

        System.out.println("\nTotal Conflicting Entry Pairs: " + conflictCount);
        System.out.println("========== END OF CONFLICT REPORT ==========");
    }


    public void entryMenu() {

        while (true) {

            System.out.println("\n===== TIMETABLE ENTRY MENU =====");
            System.out.println("1. Add Timetable Entry");
            System.out.println("2. View All Timetable Entries");
            System.out.println("3. Update Timetable Entry");
            System.out.println("4. Delete Timetable Entry");
            System.out.println("5. Back to Main Menu");
            System.out.println("6. Calculate Faculty Workload");
            System.out.println("7. Calculate Room Utilization");
            System.out.println("8. Find Faculty Free Periods");
            System.out.println("9. Find Room Free Periods");
            System.out.println("10. View Timetable by Day");
            System.out.println("11. Analyze Busiest Day");
            System.out.println("12. View Timetable by Faculty");
            System.out.println("13. View Timetable by Section");
            System.out.println("14. Generate Complete Timetable Report");
            System.out.println("15. Generate Conflict Report");

            System.out.print("Enter your choice: ");
            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }
            switch (choice) {
                case 1:
                    addEntry();
                    break;
                case 2:
                    viewEntries();
                    break;
                case 3:
                    updateEntry();
                    break;
                case 4:
                    deleteEntry();
                    break;
                case 5:
                    System.out.println("Returning to Main Menu...");
                    return;
                case 6:
                    calculateFacultyWorkload();
                    break;
                case 7:
                    calculateRoomUtilization();
                    break;
                case 8:
                    findFacultyFreePeriods();
                    break;
                case 9:
                    findRoomFreePeriods();
                    break;
                case 10:
                    viewTimetableByDay();
                    break;
                case 11:
                    analyzeBusiestDay();
                    break;
                case 12:
                    viewTimetableByFaculty();
                    break;
                case 13:
                    viewTimetableBySection();
                    break;
                case 14:
                    generateCompleteTimetableReport();
                    break;
                case 15:
                    generateConflictReport();
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    public void calculateFacultyWorkload() {
        HashMap<Integer, Long> workload = new HashMap<>();
        for (timeTableEntry entry : entryList) {
            int facultyId = entry.getFaculty().getPersonId();
            long minutes = Duration.between(
                    entry.getTimeSlot().getStartTime(),
                    entry.getTimeSlot().getEndTime()
            ).toMinutes();
            workload.put(
                    facultyId,
                    workload.getOrDefault(facultyId, 0L) + minutes
            );
        }
        System.out.println("\n===== FACULTY WORKLOAD REPORT =====");
        if (workload.isEmpty()) {
            System.out.println("No timetable entries available!");
            return;
        }
        for (Integer facultyId : workload.keySet()) {
            long totalMinutes = workload.get(facultyId);
            double totalHours = totalMinutes / 60.0;
            System.out.println("Faculty ID: " + facultyId);
            System.out.println("Total Workload: " + totalHours + " hours");
            System.out.println("--------------------------------");
        }
    }
    public void calculateRoomUtilization() {
        HashMap<Integer, Long> roomUsage = new HashMap<>();
        for (timeTableEntry entry : entryList) {
            int roomId = entry.getRoom().getRoomId();
            long minutes = Duration.between(
                    entry.getTimeSlot().getStartTime(),
                    entry.getTimeSlot().getEndTime()
            ).toMinutes();
            roomUsage.put(
                    roomId,
                    roomUsage.getOrDefault(roomId, 0L) + minutes
            );
        }
        System.out.println("\n===== ROOM UTILIZATION REPORT =====");
        if (roomUsage.isEmpty()) {
            System.out.println("No timetable entries available!");
            return;
        }
        for (Integer roomId : roomUsage.keySet()) {
            long totalMinutes = roomUsage.get(roomId);
            double totalHours = totalMinutes / 60.0;
            System.out.println("Room ID: " + roomId);
            System.out.println("Occupied Hours: " + totalHours);
            System.out.println("--------------------------------");
        }
    }

    public void findFacultyFreePeriods() {
        System.out.print("Enter Faculty ID: ");
        int facultyId = Integer.parseInt(input.nextLine());
        ArrayList<timeTableEntry> facultyEntries = new ArrayList<>();
        for (timeTableEntry entry : entryList) {
            if (entry.getFaculty().getPersonId() == facultyId) {
                facultyEntries.add(entry);
            }
        }
        if (facultyEntries.isEmpty()) {
            System.out.println("No timetable entries found for this faculty!");
            return;
        }
        for (DayOfWeek day : DayOfWeek.values()) {
            ArrayList<timeTableEntry> dailyEntries = new ArrayList<>();
            for (timeTableEntry entry : facultyEntries) {
                if (entry.getDay() == day) {
                    dailyEntries.add(entry);
                }
            }
            if (dailyEntries.size() < 2) {
                continue;
            }
            Collections.sort(dailyEntries,
                    Comparator.comparing(
                            entry -> entry.getTimeSlot().getStartTime()
                    ));
            for (int i = 0; i < dailyEntries.size() - 1; i++) {
                LocalTime currentEnd =
                        dailyEntries.get(i).getTimeSlot().getEndTime();
                LocalTime nextStart =
                        dailyEntries.get(i + 1).getTimeSlot().getStartTime();
                if (currentEnd.isBefore(nextStart)) {
                    System.out.println("Day: " + day);
                    System.out.println("Free Period: "
                            + currentEnd + " - " + nextStart);
                }
            }
        }
    }

    public void findRoomFreePeriods() {
        System.out.print("Enter Room ID: ");
        int roomId = Integer.parseInt(input.nextLine());
        ArrayList<timeTableEntry> roomEntries = new ArrayList<>();
        for (timeTableEntry entry : entryList) {
            if (entry.getRoom().getRoomId() == roomId) {
                roomEntries.add(entry);
            }
        }
        if (roomEntries.isEmpty()) {
            System.out.println("No timetable entries found for this room!");
            return;
        }
        for (DayOfWeek day : DayOfWeek.values()) {
            ArrayList<timeTableEntry> dailyEntries = new ArrayList<>();
            for (timeTableEntry entry : roomEntries) {
                if (entry.getDay() == day) {
                    dailyEntries.add(entry);
                }
            }
            if (dailyEntries.size() < 2) {
                continue;
            }
            Collections.sort(dailyEntries,
                    Comparator.comparing(
                            entry -> entry.getTimeSlot().getStartTime()
                    ));
            for (int i = 0; i < dailyEntries.size() - 1; i++) {
                LocalTime currentEnd =
                        dailyEntries.get(i).getTimeSlot().getEndTime();
                LocalTime nextStart =
                        dailyEntries.get(i + 1).getTimeSlot().getStartTime();
                if (currentEnd.isBefore(nextStart)) {
                    System.out.println("Day: " + day);
                    System.out.println("Free Period: "
                            + currentEnd + " - " + nextStart);
                }
            }
        }
    }

    public void analyzeBusiestDay() {
        HashMap<DayOfWeek, Integer> dailyClasses = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            dailyClasses.put(day, 0);
        }
        for (timeTableEntry entry : entryList) {
            DayOfWeek day = entry.getDay();
            dailyClasses.put(
                    day,
                    dailyClasses.get(day) + 1
            );
        }
        System.out.println("\n===== BUSIEST DAY REPORT =====");
        if (entryList.isEmpty()) {
            System.out.println("No timetable entries available!");
            return;
        }
        DayOfWeek busiestDay = null;
        int maximumClasses = 0;
        for (DayOfWeek day : DayOfWeek.values()) {
            int totalClasses = dailyClasses.get(day);
            System.out.println(day + " : " + totalClasses + " Classes");
            if (totalClasses > maximumClasses) {
                maximumClasses = totalClasses;
                busiestDay = day;
            }
        }
        System.out.println("\nBusiest Day: " + busiestDay);
        System.out.println("Total Classes: " + maximumClasses);
    }
    public void loadEntryRecords(ArrayList<timeTableEntry> records) {

        entryList.clear();
        entryMap.clear();

        for (timeTableEntry entry : records) {
            entryList.add(entry);
            entryMap.put(entry.getEntryId(), entry);
        }

        System.out.println("Timetable entries loaded successfully!");
    }
    public ArrayList<timeTableEntry> getAllEntries() {
        return new ArrayList<>(entryList);
    }
}
