import java.io.*;

public class TeachingMaterial {
    private String materialID;
    private String uploadDate;
    private String materialName;
    private File materialPDF;
    private String SchoolID;
    private String TeacherID;
    private String subjectID;

    public TeachingMaterial(String materialID, String uploadDate, String materialName, File materialPDF, String SchoolID, String TeacherID, String subjectID) {
        this.materialID = materialID;
        this.uploadDate = uploadDate;
        this.materialName = materialName;
        this.materialPDF = materialPDF;
        this.SchoolID = SchoolID;
        this.TeacherID = TeacherID;
        this.subjectID = subjectID;
    }

    // Getters and Setters
    public String getMaterialID() {
        return materialID;
    }

    public void setMaterialID(String materialID) {
        this.materialID = materialID;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }

    public File getMaterialPDF() {
        return materialPDF;
    }

    public void setMaterialPDF(File materialPDF) {
        this.materialPDF = materialPDF;
    }

    public String getSchoolID() {
        return SchoolID;
    }

    public void setSchoolID(String schoolID) {
        SchoolID = schoolID;
    }

    public String getTeacherID() {
        return TeacherID;
    }

    public void setTeacherID(String teacherID) {
        TeacherID = teacherID;
    }

    public String getSubjectID() {
        return subjectID;
    }

    public void setSubjectID(String subjectID) {
        this.subjectID = subjectID;
    }

}
