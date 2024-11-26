package repos;

public class ExamRecordRepo extends BaseRepo {

    public String getPassed(String examRecordID) {
        String query = "SELECT Passed FROM ExamRecord WHERE ExamRecordID = " + examRecordID;
        return executeQuery(query, "Passed");
    }

    public String getMarksEarned(String examRecordID) {
        String query = "SELECT MarksEarned FROM ExamRecord WHERE ExamRecordID = " + examRecordID;
        return executeQuery(query, "MarksEarned");
    }
}
