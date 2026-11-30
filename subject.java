package src.model;
import src.Interface.displayable;
public class subject implements displayable{
    private String subjectCode;
    private String subjectName;
    private int credits;

    public subject(String subjectCode, String subjectName, int credits) {

        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;

    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public void displayDetails() {
        System.out.println("Subject Code: " + subjectCode);
        System.out.println("Subject Name: " + subjectName);
        System.out.println("Credits: " + credits);
    }
    /*
     public String toString() {

        return "Subject Code: " + subjectCode
                + ", Subject Name: " + subjectName
                + ", Credits: " + credits;

    }

     */
}
