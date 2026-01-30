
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
public class MultiTableQueries {
    private static Connection connection;
     private static ArrayList<String>  Description = new ArrayList<String>();
     private static ArrayList<String>  ScheduledStudents = new ArrayList<String>();
     private static ArrayList<String>  WaitlistStudent = new ArrayList<String>();
     private static PreparedStatement getScheduledStudentsByClass;
     private static PreparedStatement getWaistlistedStudentsByClass;
    private static PreparedStatement getAllClassDescription;
    private static ResultSet resultSet;
    private static ResultSet resultSet3;
        private static ResultSet resultSet4;

    
    public static ArrayList<ClassDescription> getAllClassDescription(String semester)
{
    connection = DBConnection.getConnection();
        ArrayList<ClassDescription> classDescriptions  = new ArrayList<>();
        try
        {
            getAllClassDescription = connection.prepareStatement("SELECT app.class.courseCode, description, seats " +
                "FROM app.class, app.course " +
                "WHERE semester = ? " +
                "AND app.class.courseCode = app.course.courseCode " +
                "ORDER BY app.class.courseCode");
            getAllClassDescription.setString(1, semester);
            resultSet = getAllClassDescription.executeQuery();
            
            while(resultSet.next())
            {
                ClassDescription object = new ClassDescription(resultSet.getString("CourseCode"), resultSet.getString("Description"), resultSet.getInt("Seats") );
                classDescriptions.add(object);
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return classDescriptions;
    
    
}
    public static ArrayList<StudentEntry> getScheduledStudentsByClass(String semester, String courseCode)
{
    connection = DBConnection.getConnection();
        ArrayList<StudentEntry> scheduled  = new ArrayList<>();
        try
        {
            getScheduledStudentsByClass = connection.prepareStatement("SELECT app.student.StudentID, FirstName,LastNAme,Status FROM app.SCHEDULE,app.student WHERE semester = ? AND coursecode = ?"+
                    "AND app.student.StudentID = app.Schedule.studentid ORDER BY app.student.StudentID");
            getScheduledStudentsByClass.setString(1, semester);
            getScheduledStudentsByClass.setString(2, courseCode);
            resultSet3 = getScheduledStudentsByClass.executeQuery();
            
            while(resultSet3.next())
            {   if (resultSet3.getString("STATUS").equals("S")){
                StudentEntry object = new StudentEntry(resultSet3.getString(1), resultSet3.getString(2), resultSet3.getString(3));
                scheduled.add(object);
            }
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return scheduled;
    
    
}
    public static ArrayList<StudentEntry> getWaistlistedStudentsByClass(String semester, String courseCode)
{
    connection = DBConnection.getConnection();
        ArrayList<StudentEntry> waitlistedstudent = new ArrayList<>();
        try
        { 
            getWaistlistedStudentsByClass = connection.prepareStatement("SELECT app.student.StudentID, FirstName,LastNAme,Status FROM app.SCHEDULE,app.student WHERE semester = ? AND coursecode = ?"+
                    "AND app.student.StudentID = app.Schedule.studentid ORDER BY app.student.StudentID");
            getWaistlistedStudentsByClass.setString(1, semester);
            getWaistlistedStudentsByClass.setString(2, courseCode);
            resultSet4 = getWaistlistedStudentsByClass.executeQuery();
            
            while(resultSet4.next())
            {   if (resultSet4.getString("Status").equals("W")){
                   StudentEntry object = new StudentEntry(resultSet4.getString(1), resultSet4.getString(2), resultSet4.getString(3));
                   waitlistedstudent.add(object);
                }
            
                
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return waitlistedstudent;
        
    }
}
