package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class AttendanceRepo extends BaseRepo {

    //get attendance data
    public String getAttendanceDate(String attendanceID) {
        String query = "SELECT AttendanceDate FROM Attendance WHERE AttendanceID = " + attendanceID;
        return executeQuery(query, "AttendanceDate");
    }

    // get student attendance status
    public String getAttendanceStatus(String attendanceID) {
        String query = "SELECT AttendanceStatus FROM Attendance WHERE AttendanceID = " + attendanceID;
        return executeQuery(query, "AttendanceStatus");
    }

    // get student id
    public String getStudentID(String attendanceID) {
        String query = "SELECT StudentID FROM Attendance WHERE AttendanceID = " + attendanceID;
        return executeQuery(query, "StudentID");
    }

    //get subject id
    public String getSubjectID(String attendanceID) {
        String query = "SELECT SubjectID FROM Attendance WHERE AttendanceID = " + attendanceID;
        return executeQuery(query, "SubjectID");
    }

}
