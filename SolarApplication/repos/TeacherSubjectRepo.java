package repos;

public class TeacherSubjectRepo extends BaseRepo {

    //probs doesnt work correctly if it displays multiple results
    public String getTeacherSubjectID(String teacherID, String subjectID) {
        String query = "SELECT TeacherSubjectID FROM TeacherSubject WHERE TeacherID = " + teacherID + " AND subjectID = " + subjectID;
        return executeQuery(query, "TeacherSubjectID");
    }

    public String getAcademicYear(String teacherSubjectID) {
        String query = "SELECT AcademicYear FROM TeacherSubject WHERE TeacherSubjectID = " + teacherSubjectID;
        return executeQuery(query, "AcademicYear");
    }

    //probs doesnt work correctly if it displays multiple results
    public String getTeacherID(String teacherSubjectID) {
        String query = "SELECT TeacherID FROM TeacherSubject WHERE TeacherSubjectID = " + teacherSubjectID;
        return executeQuery(query, "TeacherID");
    }

    //probs doesnt work correctly if it displays multiple results
    public String getSubjectID(String teacherSubjectID) {
        String query = "SELECT subjectID FROM TeacherSubject WHERE TeacherSubjectID = " + teacherSubjectID;
        return executeQuery(query, "subjectID");
    }


}
