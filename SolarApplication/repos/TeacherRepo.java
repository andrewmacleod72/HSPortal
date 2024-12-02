package repos;

public class TeacherRepo extends BaseRepo {

    public String getDOB(String teacherID) {
        String query = "SELECT DOB FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "DOB");
    }

    public String getSchoolID(String teacherID) {
        String query = "SELECT SchoolID FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "SchoolID");
    }

    public String getFirstname(String teacherID) {
        String query = "SELECT firstname FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "firstname");
    }

    public String getSurname(String teacherID) {
        String query = "SELECT surname FROM Teacher WHERE TeacherID = " + teacherID;
        return executeQuery(query, "surname");
    }

}
