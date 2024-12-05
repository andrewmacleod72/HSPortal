package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TeacherRepo extends BaseRepo {

    public String getDOB(String teacherID) {
        String query = "SELECT DOB FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "DOB");
    }

    public String getSchoolID(String teacherID) {
        String query = "SELECT SchoolID FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "SchoolID");
    }

    public String getFirstname(String teacherID) {
        String query = "SELECT firstname FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "firstname");
    }

    public String getSurname(String teacherID) {
        String query = "SELECT surname FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "surname");
    }

    // Increments students merit by 1
    public boolean updateMerit(String studentID) {
        String query = "UPDATE Student SET Merit = Merit + 1 WHERE StudentID = " + studentID;
        return (executeChangeQuery(query));
    }

    // Increments students Demerit by 1
    public boolean updateDemerit(String studentID) {
        String query = "UPDATE Student SET Demerit = Demerit + 1 WHERE StudentID = " + studentID;
        return (executeChangeQuery(query));
    }

    public List<String> getSubjectListForTeacher(String teacherID) {

        List<String> subjects = new ArrayList<>();

        // Gets all SubjectIDs from TeacherSubject where TeacherID matches
        String query = "SELECT SubjectID FROM TeacherSubject WHERE TeacherID = ?";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, teacherID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    subjects.add(resultSet.getString("SubjectID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjects;
    }

    public List<String> getTeacherIdsForSchool(String schoolId) {
        List<String> studentIds = new ArrayList<>();
        String query = "SELECT TeacherID FROM Teacher WHERE SchoolID = ?";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    studentIds.add(resultSet.getString("TeacherID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentIds;
    }

    public ArrayList<String> getAllTeacherIDs() {
        ArrayList<String> teacherIDs = new ArrayList<>();
        String query = "SELECT TeacherID FROM Teacher";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                teacherIDs.add(resultSet.getString("TeacherID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return teacherIDs;
    }

    public String getSchoolIDByTeacherID(String teacherID) {
        String schoolID = null;
        String query = "SELECT SchoolID FROM Teacher WHERE TeacherID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, teacherID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    schoolID = resultSet.getString("SchoolID");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return schoolID;
    }




}
