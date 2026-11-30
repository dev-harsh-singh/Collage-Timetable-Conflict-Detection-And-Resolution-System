package src.fileHandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import src.model.room;
public class roomFileManager {
    private final String fileName = "room.txt";

    public void saveRooms(ArrayList<room> roomList) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (room r : roomList) {

                writer.write(
                        r.getRoomId() + "," +
                                r.getCapacity() + "," +
                                r.getRoomType()
                );

                writer.newLine();
            }

            System.out.println("Room records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving rooms: " + e.getMessage());
        }
    }
    public ArrayList<room> loadRooms() {

        ArrayList<room> loadedRooms = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int roomId = Integer.parseInt(data[0]);
                int capacity = Integer.parseInt(data[1]);
                String roomType = data[2];

                room r = new room(roomId, capacity, roomType);

                loadedRooms.add(r);
            }

            System.out.println("Room records loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading rooms: " + e.getMessage());
        }
        return loadedRooms;
    }
}
