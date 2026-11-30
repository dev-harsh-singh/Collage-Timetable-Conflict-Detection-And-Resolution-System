package src.model;

public class conflict {
    public enum conflictType{
        EACULTY_CONFLICT,
        ROOM_CONFLICT,
        SECTION_CONFLICT
    }
    private String conflictId;
    private conflictType conflictType;
    private timeTableEntry firstEntry;
    private timeTableEntry secondEntry;
    private String description;

    public conflict(String conflictId, conflictType conflictType,
                    timeTableEntry firstEntry,
                    timeTableEntry secondEntry,
                    String description){
        this.conflictId = conflictId;
        this.conflictType = conflictType;
        this.firstEntry = firstEntry;
        this.secondEntry = secondEntry;
        this.description = description;
    }
    public String getConflictId(){
        return  conflictId;
    }
    public conflictType getConflictType() {
        return conflictType;
    }

    public timeTableEntry getFirstEntry() {
        return firstEntry;
    }

    public timeTableEntry getSecondEntry() {
        return secondEntry;
    }

    public String getDescription() {
        return description;
    }
    public void displayConlict(){
        System.out.println("\n========== CONFLICT DETECTED ==========");

        System.out.println("Conflict ID: " + conflictId);
        System.out.println("Conflict Type: " + conflictType);

        System.out.println("First Entry: " + firstEntry.getEntryId());
        System.out.println("Second Entry: " + secondEntry.getEntryId());

        System.out.println("Description: " + description);

        System.out.println("=======================================");
    }
}
