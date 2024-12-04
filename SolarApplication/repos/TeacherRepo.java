package repos;

import com.mysql.cj.xdevapi.AddResult;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    // Increments students merit by 1
    public boolean updateMerit(String studentID){
        String query = "UPDATE Student SET Merit = Merit + 1 WHERE StudentID = " + studentID;
        return (executeChangeQuery(query));
    }

    // Increments students Demerit by 1
    public boolean updateDemerit(String studentID){
        String query = "UPDATE Student SET Demerit = Demerit + 1 WHERE StudentID = " + studentID;
        return (executeChangeQuery(query));
    }

    public List<String> getTeacherClassIDs(String teacherId) {

        List<String> teacherClassIDs = new ArrayList<>();

        // gets all SubjectID from  where StudentID matches in list
        String query = "SELECT TeacherClassID FROM TeacherSubject WHERE TeacherID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, teacherId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    teacherClassIDs.add(resultSet.getString("TeacherClassID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return teacherClassIDs;
    }
}
