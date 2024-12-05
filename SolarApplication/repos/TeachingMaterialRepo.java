package repos;

import java.io.*;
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

    // needs checked
    public String getSchoolID(String materialID) {
        String query = "SELECT SchoolID FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "SchoolID");
    }

    public File getMaterialPDF(String materialId) {
        String query = "SELECT pdfFile FROM TeachingMaterial WHERE MaterialID = ?";
        File pdfFile = null;

        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, materialId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    InputStream inputStream = resultSet.getBinaryStream("pdfFile");

                    pdfFile = File.createTempFile("LearningMaterial_" + materialId, ".pdf");
                    try (FileOutputStream outputStream = new FileOutputStream(pdfFile)) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;

                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, bytesRead);
                        }
                    }
                }
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }

        return pdfFile;
    }


    public Boolean addTeacherMaterial(String materialName, File pdfFile, String SchoolId, String teacherID, String subjectIDs) {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String query = "INSERT INTO TeachingMaterial (UploadDate, MaterialName, pdfFile, SchoolID, TeacherID, subjectID) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query);
             FileInputStream pdfInputStream = new FileInputStream(pdfFile))
        {
            preparedStatement.setString(1, date);
            preparedStatement.setString(2, materialName);
            preparedStatement.setBinaryStream(3, pdfInputStream);
            preparedStatement.setString(4, SchoolId);
            preparedStatement.setString(5, teacherID);
            preparedStatement.setString(6, subjectIDs);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getTeachingMaterialIDs(String subjectId) {

        List<String> teachingMaterialIDs = new ArrayList<>();

        // gets all TeachingMaterialIDs from TeacherMaterial where SubjectID matches
        String query = "SELECT MaterialID FROM TeachingMaterial WHERE SubjectID = ?";
        try (PreparedStatement preparedStatement = mysqlConn.prepareStatement(query)) {
            preparedStatement.setString(1, subjectId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    teachingMaterialIDs.add(resultSet.getString("MaterialID"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return teachingMaterialIDs;
    }

}
