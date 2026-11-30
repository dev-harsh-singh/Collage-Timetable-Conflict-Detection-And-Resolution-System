package src.management;

import src.model.room;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class roomManager {
    private ArrayList<room> roomList = new ArrayList<>();
    private HashMap<Integer, room> roomMap = new HashMap<>();
    public room findRoom(int id) {
        return roomMap.get(id);
    }

    private Scanner input;

    public roomManager(Scanner input) {
        this.input = input;
    }
    public ArrayList<room> getRoomList() {
        return new ArrayList<>(roomList);
    }
    // 1. Add Room
    public void addRoom() {

        try {
            System.out.print("Enter Room ID: ");
            int roomId = Integer.parseInt(input.nextLine());

            if (roomMap.containsKey(roomId)) {
                System.out.println("Room ID already exists!");
                return;
            }

            System.out.print("Enter Room Capacity: ");
            int capacity = Integer.parseInt(input.nextLine());

            if (capacity <= 0) {
                System.out.println("Capacity must be greater than zero!");
                return;
            }

            System.out.print("Enter Room Type: ");
            String roomType = input.nextLine().trim();

            if (roomType.isEmpty()) {
                System.out.println("Room type cannot be empty!");
                return;
            }

            room newRoom = new room(roomId, capacity, roomType);

            roomList.add(newRoom);
            roomMap.put(roomId, newRoom);

            System.out.println("Room added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input!");
        }
    }

    // 2. View All Rooms
    private void viewAllRooms() {

        if (roomList.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }

        for (room r : roomList) {
            System.out.println("--------------------");
            r.displayDetails();
        }
    }

    // 3. Search Room
    private void searchRoom() {

        System.out.print("Enter Room ID: ");

        try {
            int roomId = Integer.parseInt(input.nextLine());

            room r = roomMap.get(roomId);

            if (r == null) {
                System.out.println("Room not found!");
            } else {
                System.out.println("Room found:");
                r.displayDetails();
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Room ID!");
        }
    }

    // 4. Update Room
    private void updateRoom() {

        System.out.print("Enter Room ID to update: ");

        try {
            int roomId = Integer.parseInt(input.nextLine());

            room r = roomMap.get(roomId);

            if (r == null) {
                System.out.println("Room not found!");
                return;
            }

            System.out.print("Enter new Capacity: ");
            int capacity = Integer.parseInt(input.nextLine());

            if (capacity <= 0) {
                System.out.println("Capacity must be greater than zero!");
                return;
            }

            System.out.print("Enter new Room Type: ");
            String roomType = input.nextLine().trim();

            if (roomType.isEmpty()) {
                System.out.println("Room type cannot be empty!");
                return;
            }

            r.setCapacity(capacity);
            r.setRoomType(roomType);

            System.out.println("Room updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input!");
        }
    }

    // 5. Delete Room
    private void deleteRoom() {

        System.out.print("Enter Room ID to delete: ");

        try {
            int roomId = Integer.parseInt(input.nextLine());

            room r = roomMap.get(roomId);

            if (r == null) {
                System.out.println("Room not found!");
                return;
            }

            roomMap.remove(roomId);
            roomList.remove(r);

            System.out.println("Room deleted successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid Room ID!");
        }
    }
    // Room Management Menu
    public void roomMenu() {
        int choice;
        do {
            System.out.println("\n===== ROOM MANAGEMENT =====");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Search Room");
            System.out.println("4. Update Room");
            System.out.println("5. Delete Room");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1:
                        addRoom();
                        break;

                    case 2:
                        viewAllRooms();
                        break;

                    case 3:
                        searchRoom();
                        break;

                    case 4:
                        updateRoom();
                        break;

                    case 5:
                        deleteRoom();
                        break;

                    case 6:
                        System.out.println("Exiting Room Management...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                e.printStackTrace();
                choice = 0;
            }

        } while (choice != 6);
    }
    public void loadRoomRecords(ArrayList<room> records) {

        roomList.clear();
        roomMap.clear();

        for (room r : records) {

            roomList.add(r);
            roomMap.put(r.getRoomId(), r);
        }

        System.out.println("Room records added to manager!");
    }
}
