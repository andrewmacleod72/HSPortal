package repos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TeachingMaterialRepo extends BaseRepo{

    public String getUploadDate(String materialID) {
        String query = "SELECT UploadDate FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "UploadDate");
    }

    public String getMaterialName(String materialID) {
        String query = "SELECT MaterialName FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "MaterialName");
    }

    public String getTeacherID(String materialID) {
        String query = "SELECT TeacherID FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "TeacherID");
    }

    public String getSubjectID(String materialID) {
        String query = "SELECT subjectID FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "subjectID");
    }

    public String getLink(String materialID) {
        String query = "SELECT link FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "link");
    }

    // needs checked
    public String getSchoolID(String materialID) {
        String query = "SELECT SchoolID FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "SchoolID");
    }

    public Boolean addTeacherMaterial(String materialName, String link, String SchoolId, String teacherID, String subjectIDs) {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String query = "INSERT INTO TeachingMaterial (UploadDate, MaterialName, link, SchoolID, TeacherID, subjectID) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, date);
            preparedStatement.setString(2, materialName);
            preparedStatement.setString(3, link);
            preparedStatement.setString(4, SchoolId);
            preparedStatement.setString(5, teacherID);
            preparedStatement.setString(6, subjectIDs);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getTeachingMaterialIDs(String teacherId) {

        List<String> teachingMaterialIDs = new ArrayList<>();

        // gets all TeachingMaterialIDs from TeacherMaterial where SubjectID matches
        String query = "SELECT TeachingMaterialID FROM TeacherMaterial WHERE SubjectID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, teacherId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    teachingMaterialIDs.add(resultSet.getString("TeachingMaterialID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return teachingMaterialIDs;
    }

}
