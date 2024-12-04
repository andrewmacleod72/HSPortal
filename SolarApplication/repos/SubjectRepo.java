package repos;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SubjectRepo extends BaseRepo {

    public String getMaxMarks(String subjectID) {
        String query = "SELECT MaxMarks FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "MaxMarks");
    }

    public String getPassMarks(String subjectID) {
        String query = "SELECT PassMarks FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "PassMarks");
    }

    public String getCoreSubject(String subjectID) {
        String query = "SELECT CoreSubject FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "CoreSubject");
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

}
