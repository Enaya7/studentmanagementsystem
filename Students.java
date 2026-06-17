import java.io.Serializable;
// Serializable allows object saving
//  This class is the blueprint of a student
public class Students implements Serializable {

    private int studentID;
    private String name;
    private String department;
    private double gpa;

    // Constructor
    public Students(int studentID, String name, String department, double gpa){

        this.studentID = studentID;
        this.name = name;
        this.department = department;
        this.gpa = gpa;

    }

    // Getters
    public int getStudentID(){
        return studentID;
    }

    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    public double getGpa(){
        return gpa;
    }

    // Setters

    public void setName(String name){
        this.name = name;
    }

    public void setDepartment(String department){
        this.department = department;
    }

    public void setGpa(double gpa){
        if (gpa >= 0.0 && gpa <= 4.0) {
        this.gpa = gpa;
        } else {
            System.out.println("System Alert: Invalid GPA value ignored. Kept original or default value.");
        }
    }
    

    // Display student nicely

    public String toString(){

        return studentID +
                " | " +
                name +
                " | " +
                department +
                " | GPA: " +
                gpa;

    }

}