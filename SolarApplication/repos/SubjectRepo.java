package repos;

public class SubjectRepo extends BaseRepo {

    private AttendanceRepo attendanceRepo;

    public SubjectRepo() {
        this.attendanceRepo = new AttendanceRepo();  // Initialize AttendanceRepo
    }

    public String getSubjectName(String subjectID) {
        String query = "SELECT SubjectName FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "SubjectName");
    }

    public String getMaxMarks(String subjectID) {
        String query = "SELECT MaxMarks FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "MaxMarks");
    }

    public String getPassMarks(String subjectID) {
        String query = "SELECT PassMarks FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "PassMarks");
    }

    public Boolean getCoreSubject(String subjectID) {
        String query = "SELECT CoreSubject FROM Subject WHERE SubjectID = " + subjectID;
        return Boolean.parseBoolean(executeQuery(query, "CoreSubject"));
    }

    public Boolean getPending(String subjectID) {
        String query = "SELECT pending FROM Subject WHERE SubjectID = " + subjectID;
        return Boolean.parseBoolean(executeQuery(query, "pending"));
    }

    public String getSchoolID(String subjectID) {
        String query = "SELECT SchoolID FROM Subject WHERE SubjectID = " + subjectID;
        return executeQuery(query, "SchoolID");
    }


}
