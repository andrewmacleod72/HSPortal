package repos;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExamRecordRepo extends BaseRepo {

    public String getPassed(String examRecordID) {
        String query = "SELECT Passed FROM ExamRecord WHERE ExamRecordID = " + examRecordID;
        return executeQuery(query, "Passed");
    }

    public String getMarksEarned(String examRecordID) {
        String query = "SELECT MarksEarned FROM ExamRecord WHERE ExamRecordID = " + examRecordID;
        return executeQuery(query, "MarksEarned");
    }

    public Boolean addExamRecord(String ExamSeries, String Passed, String MarksEarned, String StudentID) {
        String query = "INSERT INTO ExamRecord (ExamSeriesID, Passed, MarksEarned, StudentID) VALUES (?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, ExamSeries);
            preparedStatement.setString(2, Passed);
            preparedStatement.setString(3, MarksEarned);
            preparedStatement.setString(4, StudentID);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
