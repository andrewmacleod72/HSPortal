package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentRepo extends BaseRepo {

    public String getFirstname(String userID) {
        String query = "SELECT firstname FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "firstName");
    }

    public String getSurname(String userID) {
        String query = "SELECT surname FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "surname");
    }

    public String getMerit(String userID) {
        String query = "SELECT Merit FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "Merit");
    }

    public String getDemerit(String userID) {
        String query = "SELECT Demerit FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "Demerit");
    }

    public List<String> getSubjectList(String studentID) {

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
        return subjects;
    }

}
