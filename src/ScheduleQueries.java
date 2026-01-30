
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jaser
 */
public class ScheduleQueries {
    private static Connection connection;
    private static ArrayList<String>  Schedule = new ArrayList<String>();
    private static ArrayList<String> WaitList = new ArrayList<String>();
    private static PreparedStatement addScheduleEntry;
    private static PreparedStatement getScheduleByStudent;
    private static PreparedStatement getScheduleStudentCount;
    private static PreparedStatement getWaitlistedStudentsByClass;
    private static PreparedStatement dropStudentScheduleByCourse;
    private static PreparedStatement dropScheduleByCourse;
    private static PreparedStatement updateScheduleEntry;
    private static ResultSet resultSet1;
    private static ResultSet resultSet2;
        private static ResultSet resultSet4;

    
    
    public static void addScheduleEntry(ScheduleEntry entry){
        connection = DBConnection.getConnection();
        try
        {
             addScheduleEntry = connection.prepareStatement("INSERT INTO app.SCHEDULE (SEMESTER, COURSECODE, STUDENTID, STATUS, TIMESTAMP) VALUES (?, ?, ?, ?, ?)");
        addScheduleEntry.setString(1, entry.getSemester());
        addScheduleEntry.setString(2, entry.getCourseCode());
        addScheduleEntry.setString(3, entry.getStudentID());
        addScheduleEntry.setString(4, entry.getStatus());
        addScheduleEntry.setTimestamp(5, entry.getTimestamp());
        addScheduleEntry.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
    }
    public static ArrayList<ScheduleEntry> getScheduleByStudent(String semester, String studentID)
{
    connection = DBConnection.getConnection();
        ArrayList<ScheduleEntry> schedule = new ArrayList<>();
        try
        {
            //System.out.println(semester);
            //System.out.println(studentID);
            getScheduleByStudent = connection.prepareStatement("select semester, courseCode, StudentID, Status, Timestamp from app.Schedule where semester=? AND studentID=?");
            getScheduleByStudent.setString(1, semester);
            getScheduleByStudent.setString(2, studentID);
            resultSet1 = getScheduleByStudent.executeQuery();
            
            while(resultSet1.next())
            {
                ScheduleEntry object = new ScheduleEntry(resultSet1.getString(1), resultSet1.getString(2), resultSet1.getString(3), resultSet1.getString(4), resultSet1.getTimestamp(5) );
                schedule.add(object);
            }
            //System.out.println(schedule);
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return schedule;
        
}
    public static int  getScheduledStudentCount(String currentSemester, String courseCode)
    {
        connection = DBConnection.getConnection();
        int count = 0; 
        try
        {
            getScheduleByStudent = connection.prepareStatement("select count(StudentID) from app.Schedule where semester = ? and CourseCode = ?");
            getScheduleByStudent.setString(1, currentSemester);
            getScheduleByStudent.setString(2, courseCode);
            resultSet2 = getScheduleByStudent.executeQuery();
            resultSet2.next();
            count = resultSet2.getInt(1);

            
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return count;
        
    }
        public static ArrayList<ScheduleEntry> getWaitlistedStudentsByClass(String semester, String courseCode)
{
    connection = DBConnection.getConnection();
        ArrayList<ScheduleEntry> waitlistedstudent = new ArrayList<>();
        try
        { 
            getWaitlistedStudentsByClass = connection.prepareStatement("select semester, courseCode, StudentID, Status, Timestamp from app.Schedule where semester=? AND courseCode=?");
            getWaitlistedStudentsByClass.setString(1, semester);
            getWaitlistedStudentsByClass.setString(2, courseCode);
            resultSet4 = getWaitlistedStudentsByClass.executeQuery();
            
            while(resultSet4.next())
            {   if (resultSet4.getString("Status").equals("W")){
                   ScheduleEntry object = new ScheduleEntry(resultSet4.getString(1), resultSet4.getString(2), resultSet4.getString(3), resultSet4.getString(4), resultSet4.getTimestamp(5) );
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
        public static void dropStudentScheduleByCourse(String semester, String studentID, String courseCode){
            connection = DBConnection.getConnection();
        try
        {
            dropStudentScheduleByCourse = connection.prepareStatement("delete from app.Schedule Where semester=? AND studentID = ? AND courseCode =?");
            dropStudentScheduleByCourse.setString(1, semester);
            dropStudentScheduleByCourse.setString(2, studentID);
            dropStudentScheduleByCourse.setString(3, courseCode);
            dropStudentScheduleByCourse.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
    }
    public static void dropScheduleByCourse(String semester, String courseCode)
    {
        connection = DBConnection.getConnection();
        try
        {
            dropScheduleByCourse = connection.prepareStatement("delete from app.Schedule Where semester=? AND courseCode =?");
            dropScheduleByCourse.setString(1, semester);
            dropScheduleByCourse.setString(2, courseCode);
            dropScheduleByCourse.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        }
        public static void updateScheduleEntry(ScheduleEntry entry){
            connection = DBConnection.getConnection();
        try
        {
            updateScheduleEntry = connection.prepareStatement("update app.Schedule SET Status = ? Where STUDENTID = ? AND courseCode= ?");
            updateScheduleEntry.setString(1, "S");
            updateScheduleEntry.setString(2, entry.getStudentID());
            updateScheduleEntry.setString(3, entry.getCourseCode());
            
            updateScheduleEntry.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
    }
        
}
    
        
        

