
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jaser
 */
public class StudentQueries {
    private static Connection connection;
     private static ArrayList<String>  Students = new ArrayList<String>();
    private static PreparedStatement addStudent;
    private static PreparedStatement getAllStudents;
    private static PreparedStatement getStudent;
    private static PreparedStatement dropStudent;
    private static ResultSet resultSet;
    private static ResultSet resultSet2;
    
    
     public static void addStudents(StudentEntry student)
    {
        connection = DBConnection.getConnection();
        try
        {
             addStudent = connection.prepareStatement("INSERT INTO app.STUDENT (STUDENTID, FIRSTNAME, LASTNAME) VALUES (?,?,?)");
        addStudent.setString(1,student.getStudentID());
        addStudent.setString(2, student.getFirstName());
        addStudent.setString(3, student.getLastName());
        addStudent.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
    }
        public static ArrayList<StudentEntry> getAllStudents()
{
    connection = DBConnection.getConnection();
        ArrayList<StudentEntry> Students = new ArrayList<>();
        try
        {
            getAllStudents = connection.prepareStatement("SELECT STUDENTID, FIRSTNAME, LASTNAME FROM app.STUDENT ORDER BY LASTNAME");
            resultSet = getAllStudents.executeQuery();
            
            while(resultSet.next())
            {
                StudentEntry object = new StudentEntry(resultSet.getString(1), resultSet.getString(2), resultSet.getString(3) );
                Students.add(object);
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return Students;
    
    
}
        public static StudentEntry getStudent(String studentID){
           connection = DBConnection.getConnection();
        ArrayList<StudentEntry> students = new ArrayList<>();
        try
        {
            getStudent = connection.prepareStatement("select StudentID, FirstName, LastName from app.Student" +" WHERE STUDENTID = ?");
            getStudent.setString(1,studentID);
            resultSet2 = getStudent.executeQuery();
            
            while(resultSet2.next())
            {
                StudentEntry object = new StudentEntry(resultSet2.getString(1), resultSet2.getString(2), resultSet2.getString(3) );
                students.add(object);
           }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return students.get(0);
    }
    public static void dropStudent(String studentID)
    {   
        connection = DBConnection.getConnection();
        try
        {
            dropStudent = connection.prepareStatement("DELETE FROM app.STUDENT WHERE STUDENTID = ?");
            dropStudent.setString(1, studentID);
            dropStudent.executeUpdate();
            connection.commit();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
    }
}
