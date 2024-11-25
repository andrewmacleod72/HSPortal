package repos;

public class TeachingMaterialRepo extends BaseRepo{

    public String getUploadDate(String materialID) {
        String query = "SELECT UploadDate FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "UploadDate");
    }

    public String getMaterialName(String materialID) {
        String query = "SELECT MaterialName FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "MaterialName");
    }

    // needs checked
    public String getSchoolID(String materialID) {
        String query = "SELECT SchoolID FROM TeachingMaterial WHERE MaterialID = " + materialID;
        return executeQuery(query, "SchoolID");
    }

}
