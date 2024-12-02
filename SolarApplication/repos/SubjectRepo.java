package repos;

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

}
