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

    public boolean getCertificate(String userID) {
        String query = "SELECT CertificateQualified FROM Student WHERE StudentID = " + userID;
        return Boolean.parseBoolean(executeQuery(query, "CertificateQualified"));
    }

    public String getSchoolYear(String userID) {
        String query = "SELECT SchoolYear FROM Student WHERE StudentID = " + userID;
        return executeQuery(query, "SchoolYear");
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

    public List<String> getStudentIdsForTeacher(String teacherId) {
        List<String> studentIds = new ArrayList<>();
        String query = """
        SELECT DISTINCT c.StudentID
        FROM Curriculum c
        INNER JOIN TeacherSubject ts ON c.subjectID = ts.subjectID
        WHERE ts.TeacherID = ?
    """;

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, teacherId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    studentIds.add(resultSet.getString("StudentID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentIds;
    }

    public List<String> getStudentIdsForSchool(String schoolId) {
        List<String> studentIds = new ArrayList<>();
        String query = "SELECT StudentID FROM Student WHERE SchoolID = ?";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, schoolId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    studentIds.add(resultSet.getString("StudentID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentIds;
    }

    public ArrayList<String> getAllStudentIDs() {
        ArrayList<String> studentIDs = new ArrayList<>();
        String query = "SELECT StudentID FROM Student";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                studentIDs.add(resultSet.getString("StudentID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return studentIDs;
    }


    public String getSchoolIDByStudentID(String studentID) {
        String schoolID = null;
        String query = "SELECT SchoolID FROM Student WHERE StudentID = ?";

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, studentID);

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
