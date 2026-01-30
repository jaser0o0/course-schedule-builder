/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jaser
 */
public class StudentEntry {
    private String StudentID;
    private String FirstName;
    private String LastName;

    public StudentEntry(String StudentID, String FirstName, String LastName) {
        this.StudentID = StudentID;
        this.FirstName = FirstName;
        this.LastName = LastName;
    }

    public String getStudentID() {
        return StudentID;
    }

    public String getFirstName() {
        return FirstName;
    }

    public String getLastName() {
        return LastName;
    }
    public String getFullName(){
        return getLastName() + ',' + getFirstName();
    }
    public String getStudentinfo(){
        return getLastName() + ',' + getFirstName()+' '+ getStudentID();
     }
    @Override
    public String toString() {
        return LastName + ", " + FirstName; // Display format for combo box
    }
    
}
