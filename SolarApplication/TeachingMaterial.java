public class TeachingMaterial {
    private String materialID;
    private String uploadDate;
    private String materialName;
    private String materialURL;

    public TeachingMaterial(String materialID, String uploadDate, String materialName, String materialURL) {
        this.materialID = materialID;
        this.uploadDate = uploadDate;
        this.materialName = materialName;
        this.materialURL = materialURL;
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

    public String getMaterialURL() {
        return materialURL;
    }

    public void setMaterialURL(String materialURL) {
        this.materialURL = materialURL;
    }


}
