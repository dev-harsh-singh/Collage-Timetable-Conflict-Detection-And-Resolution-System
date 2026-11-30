package src.model;
import src.Interface.displayable;
public class section implements displayable{
    private String sectionId;
    private String program;
    private int semester;
    private int studentStrength;
    public section(String sectionId, String program, int semester, int studentStrength){
        this.sectionId = sectionId;
        this.program = program;
        this.semester = semester;
        this.studentStrength = studentStrength;
    }
    public String getSectionId() {
        return sectionId;
    }

    public void setSectionId(String sectionId) {
        this.sectionId = sectionId;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public int getStudentStrength() {
        return studentStrength;
    }

    public void setStudentStrength(int studentStrength) {
        this.studentStrength = studentStrength;
    }
    @Override
    public void displayDetails() {
        System.out.println("Section ID: " + sectionId);
        System.out.println("Program: " + program);
        System.out.println("Semester: " + semester);
        System.out.println("Student Strength: " + studentStrength);
    }
    /*
    public String toString() {

        return "Section: " + sectionId
                + ", Program: " + program
                + ", Semester: " + semester
                + ", Students: " + studentStrength;

    }
    */
}
