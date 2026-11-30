package src.fileHandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalTime;

import src.model.timeSlot;
public class timeSlotFileManager {
    private final String fileName = "timeSlot.txt";

    public void saveTimeSlots(ArrayList<timeSlot> timeSlotList) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (timeSlot t : timeSlotList) {

                writer.write(
                        t.getTimeSlotId() + "," +
                                t.getStartTime() + "," +
                                t.getEndTime()
                );

                writer.newLine();
            }

            System.out.println("TimeSlot records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving TimeSlots: " + e.getMessage());
        }
    }

    public ArrayList<timeSlot> loadTimeSlots() {

        ArrayList<timeSlot> loadedTimeSlots = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);

                LocalTime startTime = LocalTime.parse(data[1]);
                LocalTime endTime = LocalTime.parse(data[2]);

                timeSlot t = new timeSlot(id, startTime, endTime);

                loadedTimeSlots.add(t);
            }

            System.out.println("TimeSlot records loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading TimeSlots: " + e.getMessage());
        }

        return loadedTimeSlots;
    }
}
