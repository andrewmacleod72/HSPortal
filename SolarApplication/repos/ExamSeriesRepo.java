package repos;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExamSeriesRepo extends BaseRepo {

    public String getSeriesName(String examSeriesID) {
        String query = "SELECT SeriesName FROM ExamSeries WHERE ExamSeriesID = " + examSeriesID;
        return executeQuery(query, "SeriesName");
    }

    public String getMaxMarks(String examSeriesID) {
        String query = "SELECT MaxMarks FROM ExamSeries WHERE ExamSeriesID = " + examSeriesID;
        return executeQuery(query, "MaxMarks");
    }

    public Boolean addExamSeries(String SeriesName, String MaxMarks, String SubjectID) {
        String query = "INSERT INTO ExamSeries (SeriesName, MaxMarks, subjectID) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, SeriesName);
            preparedStatement.setString(2, MaxMarks);
            preparedStatement.setString(3, SubjectID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}