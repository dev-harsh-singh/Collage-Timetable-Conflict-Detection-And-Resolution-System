package src.model;
import src.Interface.displayable;
public class room implements displayable{
    private int roomId;
    private int capacity;
    private String roomType;
    public room(int roomId, int capacity, String roomType){
        this.roomId = roomId;
        this.capacity = capacity;
        this.roomType = roomType;
    }
    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    public void displayDetails() {

        System.out.println("Room ID: " + roomId);
        System.out.println("Capacity: " + capacity);
        System.out.println("Room Type: " + roomType);

    }
    /*
    public String toString() {

        return "Room ID: " + roomId
                + ", Capacity: " + capacity
                + ", Type: " + roomType;

    }
    */
}
