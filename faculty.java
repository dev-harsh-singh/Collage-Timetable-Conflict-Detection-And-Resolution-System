package src.model;

public class faculty extends person{
    private String department;
    private String specialization;
    public faculty(int facultyId, String name, String email ,String department, String specialization){
        super(facultyId, name, email);
        this.department = department;
        this.specialization = specialization;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public void displayDetails() {
        System.out.println("Faculty ID: " + getPersonId());
        System.out.println("Faculty Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + department);
        System.out.println("Specialization: " + specialization);
    }
}
