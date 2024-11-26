package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentRepo extends BaseRepo {

    public String getFirstName(String userID) {
        String query = "SELECT firstName FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "firstName");
    }

    public String getLastName(String userID) {
        String query = "SELECT lastName FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "lastName");
    }

    public String getMerit(String userID) {
        String query = "SELECT Merit FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "Merit");
    }

    public String getDemerit(String userID) {
        String query = "SELECT Demerit FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "Demerit");
    }

    public List<String> viewCurriculum(String studentID) {

        List<String> subjectNames = new ArrayList<>();
        List<String> subjects = new ArrayList<>();

        // gets all SubjectID from Curriculum where StudentID matches in list
        String query = "SELECT SubjectID FROM Curriculum WHERE StudentID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, studentID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    subjects.add(resultSet.getString("SubjectID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        /*
            //uncomment below to return the list of subject ids
            return subjects
         */

        // gets all subjectNames from list of SubjectIDs and adds to list
        String namesQuery = "SELECT SubjectName FROM Subject WHERE SubjectID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(namesQuery)) {
            for (String s : subjects) {
                preparedStatement.setString(1, s);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        subjectNames.add(resultSet.getString("SubjectName"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjectNames; // Return the list of SubjectNames
    }
}
