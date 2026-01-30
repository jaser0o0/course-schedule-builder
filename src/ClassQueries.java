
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
public class ClassQueries {
    private static Connection connection;
     private static ArrayList<String>  classes = new ArrayList<String>();
    private static PreparedStatement addClass;
    private static PreparedStatement getAllCourseCode;
    private static PreparedStatement getClassSeats;
    private static PreparedStatement dropClass;
    private static ResultSet resultSet;
    private static ResultSet resultSet2;
    private static ResultSet resultSet3;
    
    
     public static void addClass(ClassEntry Class)
    {
        connection = DBConnection.getConnection();
        try
        {
             addClass = connection.prepareStatement("INSERT INTO app.CLASS (SEMESTER, COURSECODE, SEATS) VALUES (?, ?, ?)");
        addClass.setString(1, Class.getSemester());
        addClass.setString(2, Class.getCourseCode());
        addClass.setInt(3, Class.getSeats());
        addClass.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
        
    
       
     }
     public static ArrayList<String> getAllCourseCodes(String semester)
{
    connection = DBConnection.getConnection();
        ArrayList<String> CourseCode = new ArrayList<String>();
        try
        {
            getAllCourseCode = connection.prepareStatement("select CourseCode from app.Class where semester = ?");
            getAllCourseCode.setString(1, semester);
            resultSet2 = getAllCourseCode.executeQuery();
            
            while(resultSet2.next())
            {
                CourseCode.add(resultSet2.getString(1));
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return CourseCode;
   
}
     public static int getClassSeats(String semester, String courseCode){
         connection = DBConnection.getConnection();
        int result= 0;
        try
        {
            getClassSeats = connection.prepareStatement("select seats from app.class where semester = ? and courseCode = ?");
            getClassSeats.setString(1, semester);
            getClassSeats.setString(2, courseCode);
            resultSet3 = getClassSeats.executeQuery();
            
            while(resultSet3.next())
            {
                result = resultSet3.getInt(1);
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
        return result;
     }
     public static void dropClass(String semester, String courseCode){
         connection = DBConnection.getConnection();
        try
        {
            dropClass = connection.prepareStatement("delete from app.CLASS where courseCode = ? AND semester = ?");
            dropClass.setString(2, semester);
            dropClass.setString(1, courseCode);
            dropClass.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
    }
}
