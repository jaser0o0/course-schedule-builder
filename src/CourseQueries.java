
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
public class CourseQueries {
     private static Connection connection;
     private static ArrayList<String>  courses = new ArrayList<String>();
    private static PreparedStatement addCourse;
    private static PreparedStatement getAllCourseCode;
    private static ResultSet resultSet;

    
public static void addCourse(CourseEntry Course)
{
connection = DBConnection.getConnection();
        try
        {
             addCourse = connection.prepareStatement("INSERT INTO app.COURSE (COURSECODE,DESCRIPTION) VALUES (?, ?)");
        addCourse.setString(1, Course.getCourseCode());
        addCourse.setString(2, Course.getDescription());
        addCourse.executeUpdate();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        
    }

public static ArrayList<String> getAllCourseCode()
{
    connection = DBConnection.getConnection();
        ArrayList<String> CourseCode = new ArrayList<String>();
        try
        {
            getAllCourseCode = connection.prepareStatement("select CourseCode from app.COURSE order by CourseCode");
            resultSet = getAllCourseCode.executeQuery();
            
            while(resultSet.next())
            {
                CourseCode.add(resultSet.getString(1));
            }
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return CourseCode;
    
}
}