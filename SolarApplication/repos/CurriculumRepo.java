package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CurriculumRepo extends BaseRepo {

    // get CurriculumYear by CurriculumID
    public String getCurriculumYear(String curriculumID) {
        String query = "SELECT CurriculumYear FROM Curriculum WHERE CurriculumID = " + curriculumID;
        return executeQuery(query, "CurriculumYear");
    }

    // get Optional by CurriculumID
    public String getOptional(String curriculumID) {
        String query = "SELECT Optional FROM Curriculum WHERE CurriculumID = " + curriculumID;
        return executeQuery(query, "Optional");
    }

    // get StudentID by CurriculumID
    public String getStudentID(String curriculumID) {
        String query = "SELECT StudentID FROM Curriculum WHERE CurriculumID = " + curriculumID;
        return executeQuery(query, "StudentID");
    }

    // get SubjectID by CurriculumID
    public String getSubjectID(String curriculumID) {
        String query = "SELECT SubjectID FROM Curriculum WHERE CurriculumID = " + curriculumID;
        return executeQuery(query, "SubjectID");
    }

    // view curriculum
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
