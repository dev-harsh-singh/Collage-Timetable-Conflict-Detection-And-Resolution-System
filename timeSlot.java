package src.model;
import java.time.LocalTime;
public class timeSlot {
    private int timeslotId;
    private LocalTime startTime;
    private LocalTime endTime;
    public timeSlot(int timeslotId, LocalTime startTime, LocalTime endTime){
        if (!startTime.isBefore(endTime)){
            throw new IllegalArgumentException(
                    "End Time must be after start time."
            );
        }
        this.timeslotId = timeslotId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    public int getTimeSlotId() {
        return timeslotId;
    }
    public void setTimeSlotId(int timeslotId) {
        this.timeslotId = timeslotId;
    }
    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        if (!startTime.isBefore(endTime)){
            throw new IllegalArgumentException(
                    "Start time must be before end time."
            );
        }
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }
    public void setEndTime(LocalTime endTime){
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException(
                    "End time must be after start time."
            );
        }
        this.endTime = endTime;
    }
    public boolean overlaps(timeSlot other) {
        return startTime.isBefore(other.endTime)
                && other.startTime.isBefore(endTime);

    }
    public void displayDetails() {
        System.out.println("Time Slot ID: " + timeslotId);
        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + endTime);
    }
    /* public String toString() {

        return startTime + " - " + endTime;

    }
    */
}
