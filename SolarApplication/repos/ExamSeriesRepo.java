package repos;

public class ExamSeriesRepo extends BaseRepo {

    public String getSeriesName(String examSeriesID) {
        String query = "SELECT SeriesName FROM ExamSeries WHERE ExamSeriesID = " + examSeriesID;
        return executeQuery(query, "SeriesName");
    }

    public String getMaxMarks(String examSeriesID) {
        String query = "SELECT MaxMarks FROM ExamSeries WHERE ExamSeriesID = " + examSeriesID;
        return executeQuery(query, "MaxMarks");
    }

}
