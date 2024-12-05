package repos;

public class AttendanceRepo extends BaseRepo {

    // get student id
    public String getAttendanceID(String studentID)  {
        String query = "SELECT AttendanceID FROM Attendance WHERE StudentID = " + studentID;
        return executeQuery(query, "StudentID");
    }

    public Float getAverageAttendance(String subjectID) {
        String query = "SELECT AVG((actualAttendance * 1.0 / possibleAttendance) * 100) AS averageAttendance " +
                "FROM Attendance WHERE subjectID = " + subjectID;

        String result = executeQuery(query, "averageAttendance");
        return (result == null) ? 0.0f : Float.parseFloat(result);
    }


    public Integer getPossibleAttendance(String studentID, String subjectID)  {
        String query = "SELECT possibleAttendance FROM Attendance WHERE studentID = " + studentID + " AND subjectID = " + subjectID;
        return Integer.parseInt(executeQuery(query, "possibleAttendance"));
    }

    public Integer getActualAttendance(String studentID, String subjectID) {
        String query = "SELECT actualAttendance FROM Attendance WHERE studentID = " + studentID + " AND subjectID = " + subjectID;
        return Integer.parseInt(executeQuery(query, "actualAttendance"));
    }

    public float getAttendanceTotal(String studentID, String subjectID) {
        return ((float) getActualAttendance(studentID, subjectID) / getPossibleAttendance(studentID, subjectID)) * 100;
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
