package src.fileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.DayOfWeek;
import java.time.LocalTime;

import src.model.faculty;
import src.model.room;
import src.model.subject;
import src.model.section;
import src.model.timeSlot;

import src.management.facultyManager;
import src.management.roomManager;
import src.management.subjectManager;
import src.management.sectionManager;
import src.management.timeSlotManager;

import src.model.timeTableEntry;
public class timeTableFileManager {
    private final String fileName = "timetable.txt";

    public void saveEntries(ArrayList<timeTableEntry> entries) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (timeTableEntry entry : entries) {

                writer.write(
                        entry.getEntryId() + "," +
                                entry.getFaculty().getPersonId() + "," +
                                entry.getRoom().getRoomId() + "," +
                                entry.getSubject().getSubjectCode() + "," +
                                entry.getSection().getSectionId() + "," +
                                entry.getDay() + "," +
                                entry.getTimeSlot().getStartTime() + "," +
                                entry.getTimeSlot().getEndTime()
                );

                writer.newLine();
            }

            System.out.println("Timetable entries saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving timetable: " + e.getMessage());
        }
    }
    public ArrayList<timeTableEntry> loadEntries(
            facultyManager facultyManager,
            roomManager roomManager,
            subjectManager subjectManager,
            sectionManager sectionManager,
            timeSlotManager timeSlotManager) {

        ArrayList<timeTableEntry> loadedEntries = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String entryId = data[0];

                int facultyId = Integer.parseInt(data[1]);
                int roomId = Integer.parseInt(data[2]);

                String subjectCode = data[3];
                String sectionId = data[4];

                DayOfWeek day = DayOfWeek.valueOf(data[5]);

                LocalTime startTime = LocalTime.parse(data[6]);
                LocalTime endTime = LocalTime.parse(data[7]);

                faculty faculty = facultyManager.findFaculty(facultyId);
                room room = roomManager.findRoom(roomId);
                subject subject = subjectManager.findSubject(subjectCode);
                section section = sectionManager.findSection(sectionId);

                // Find the existing time slot
                timeSlot timeSlot = null;

                for (timeSlot slot : timeSlotManager.getAllTimeSlots()) {
                    if (slot.getStartTime().equals(startTime)
                            && slot.getEndTime().equals(endTime)) {
                        timeSlot = slot;
                        break;
                    }
                }

                if (faculty != null && room != null &&
                        subject != null && section != null &&
                        timeSlot != null) {

                    timeTableEntry entry = new timeTableEntry(
                            entryId, faculty, room, subject,
                            section, day, timeSlot
                    );

                    loadedEntries.add(entry);
                }
            }

            System.out.println("Timetable entries loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading timetable: " + e.getMessage());
        }

        return loadedEntries;
    }
}
