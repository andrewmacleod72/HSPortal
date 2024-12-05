package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubjectRepo extends BaseRepo {

    public AttendanceRepo attendanceRepo;

    public SubjectRepo() {
        this.attendanceRepo = new AttendanceRepo();  // Initialize AttendanceRepo
    }

    public String getSubjectName(String subjectID) {
        String query = "SELECT SubjectName FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "SubjectName");
    }

    public String getMaxMarks(String subjectID) {
        String query = "SELECT MaxMarks FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "MaxMarks");
    }

    public String getPassMarks(String subjectID) {
        String query = "SELECT PassMarks FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "PassMarks");
    }

    public Boolean getCoreSubject(String subjectID) {
        String query = "SELECT CoreSubject FROM Subject WHERE SubjectID = " + subjectID;
        return Boolean.parseBoolean(executeQuery(query, "CoreSubject"));
    }

    public String getSchoolID(String subjectID) {
        String query = "SELECT SchoolID FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "SchoolID");
    }

    public Boolean getPending(String subjectID) {
        String query = "SELECT pending FROM Subject WHERE SubjectID = " + subjectID;
        return Boolean.parseBoolean(executeQuery(query, "pending"));
    }

    public Boolean addSubject(String name, String max, String pass, String core, String schoolID) {
        String query = "INSERT INTO Subject (SubjectName, MaxMarks, PassMarks, CoreSubject, SchoolID) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, max);
            preparedStatement.setString(3, pass);
            preparedStatement.setString(4, core);
            preparedStatement.setString(5, schoolID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<String> getSubjectIdsForSchool(String schoolID) {
        String query = "SELECT SubjectID FROM Subject WHERE SchoolID = ?";
        ArrayList<String> subjectIds = new ArrayList<>();

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                subjectIds.add(resultSet.getString("SubjectID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjectIds;
    }


}
