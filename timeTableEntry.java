package src.model;
import java.time.DayOfWeek;
public class timeTableEntry {
    private String entryId;
    private faculty faculty;
    private room room;
    private subject subject;
    private section section;
    private DayOfWeek day;
    private timeSlot timeSlot;
    public timeTableEntry(String entryId, faculty faculty,
                          room room, subject subject,
                          section section, DayOfWeek day,
                          timeSlot timeSlot){
        this.entryId = entryId;
        this.faculty = faculty;
        this.room = room;
        this.subject = subject;
        this.section = section;
        this.day = day;
        this.timeSlot = timeSlot;
    }
    public String getEntryId() {
        return entryId;
    }

    public faculty getFaculty() {
        return faculty;
    }

    public room getRoom() {
        return room;
    }

    public subject getSubject() {
        return subject;
    }

    public section getSection() {
        return section;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public timeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(timeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }
    public String toString() {

        return "\nEntry ID: " + entryId
                + "\nFaculty: " + faculty.getName()
                + "\nSubject: " + subject.getSubjectName()
                + "\nRoom: " + room.getRoomId()
                + "\nSection: " + section.getSectionId()
                + "\nDay: " + day
                + "\nTime: " + timeSlot;

    }
}
