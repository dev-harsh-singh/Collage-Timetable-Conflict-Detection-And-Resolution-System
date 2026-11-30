package src.management;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.time.LocalTime;
import src.model.timeSlot;

public class timeSlotManager {
    private ArrayList<timeSlot> timeSlotList;
    public ArrayList<timeSlot> getAllTimeSlots() {
        return new ArrayList<>(timeSlotList);
    }
    private HashMap<Integer, timeSlot> timeSlotMap;
    public timeSlot findTimeSlot(int id) {
        return timeSlotMap.get(id);
    }
    private Scanner input;

    public timeSlotManager(Scanner input) {
        this.input = input;
        timeSlotList = new ArrayList<>();
        timeSlotMap = new HashMap<>();
    }
    public void addTimeSlot() {

        try {
            System.out.print("Enter Time Slot ID: ");
            int id = Integer.parseInt(input.nextLine());

            if (timeSlotMap.containsKey(id)) {
                System.out.println("Time Slot ID already exists!");
                return;
            }

            System.out.print("Enter Start Time (HH:mm): ");
            LocalTime startTime = LocalTime.parse(input.nextLine());

            System.out.print("Enter End Time (HH:mm): ");
            LocalTime endTime = LocalTime.parse(input.nextLine());

            // Check for duplicate time periods
            for (timeSlot slot : timeSlotList) {

                if (slot.getStartTime().equals(startTime)
                        && slot.getEndTime().equals(endTime)) {

                    System.out.println("This time slot already exists!");
                    return;
                }
            }

            // Create time slot object
            timeSlot newSlot = new timeSlot(id, startTime, endTime);

            // Store in ArrayList and HashMap
            timeSlotList.add(newSlot);
            timeSlotMap.put(id, newSlot);

            System.out.println("Time Slot added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a number.");

        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid time format! Use HH:mm (e.g. 09:30).");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllTimeSlots() {

        if (timeSlotList.isEmpty()) {
            System.out.println("No time slots available!");
            return;
        }

        System.out.println("\n===== ALL TIME SLOTS =====");

        for (timeSlot slot : timeSlotList) {
            slot.displayDetails();
            System.out.println("-------------------------");
        }
    }

    private void searchTimeSlot() {

        try {
            System.out.print("Enter Time Slot ID to search: ");
            int id = Integer.parseInt(input.nextLine());

            timeSlot slot = timeSlotMap.get(id);

            if (slot == null) {
                System.out.println("Time Slot not found!");
            } else {
                System.out.println("\nTime Slot found:");
                slot.displayDetails();
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a number.");
        }
    }


    private void updateTimeSlot() {

        try {
            System.out.print("Enter Time Slot ID to update: ");
            int id = Integer.parseInt(input.nextLine());

            timeSlot slot = timeSlotMap.get(id);

            if (slot == null) {
                System.out.println("Time Slot not found!");
                return;
            }

            System.out.print("Enter New Start Time (HH:mm): ");
            LocalTime startTime = LocalTime.parse(input.nextLine());

            System.out.print("Enter New End Time (HH:mm): ");
            LocalTime endTime = LocalTime.parse(input.nextLine());

            if (!startTime.isBefore(endTime)) {
                System.out.println("End time must be after start time!");
                return;
            }

            // Check overlapping time slots
            for (timeSlot t : timeSlotList) {

                if (t.getTimeSlotId() != id &&
                        startTime.isBefore(t.getEndTime()) &&
                        endTime.isAfter(t.getStartTime())) {

                    System.out.println("Time slot overlaps with another slot!");
                    return;
                }
            }

            // Update existing object
            slot.setStartTime(startTime);
            slot.setEndTime(endTime);

            System.out.println("Time Slot updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a number.");

        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid time format! Use HH:mm.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void deleteTimeSlot() {

        try {
            System.out.print("Enter Time Slot ID to delete: ");
            int id = Integer.parseInt(input.nextLine());

            timeSlot slot = timeSlotMap.get(id);

            if (slot == null) {
                System.out.println("Time Slot not found!");
                return;
            }

            timeSlotMap.remove(id);
            timeSlotList.remove(slot);

            System.out.println("Time Slot deleted successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a number.");
        }
    }

    public void timeSlotMenu() {

        int choice;

        do {
            System.out.println("\n===== TIME SLOT MANAGEMENT =====");
            System.out.println("1. Add Time Slot");
            System.out.println("2. View All Time Slots");
            System.out.println("3. Search Time Slot");
            System.out.println("4. Update Time Slot");
            System.out.println("5. Delete Time Slot");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        addTimeSlot();
                        break;

                    case 2:
                        viewAllTimeSlots();
                        break;

                    case 3:
                        searchTimeSlot();
                        break;

                    case 4:
                        updateTimeSlot();
                        break;

                    case 5:
                        deleteTimeSlot();
                        break;

                    case 6:
                        System.out.println("Exiting Time Slot Management...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            }

        } while (choice != 6);
    }

    public void loadTimeSlotRecords(ArrayList<timeSlot> records) {

        timeSlotList.clear();
        timeSlotMap.clear();

        for (timeSlot t : records) {

            timeSlotList.add(t);
            timeSlotMap.put(t.getTimeSlotId(), t);
        }

        System.out.println("TimeSlot records added to manager!");
    }
}
