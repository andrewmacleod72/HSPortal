public class SchoolManager extends User {

    private final String schoolId;
    private String schoolName;
    private String status;
    private String phoneNumber;
    private String address;
    private int maxOptional;
    private String subjectsPassedReq;
    private int minOptional;

    public SchoolManager(String userId, String password, String email, String schoolId,
                         String schoolName, String status, String phoneNumber, String address,
                         int maxOptional, String subjectsPassedReq, int minOptional, String firstname, String surname) {
        super(userId, password, email, schoolId, Role.MANAGER, firstname, surname, schoolName);
        this.schoolId = String.valueOf(userId);
        this.schoolName = schoolName;
        this.status = status;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.maxOptional = maxOptional;
        this.subjectsPassedReq = subjectsPassedReq;
        this.minOptional = minOptional;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getMaxOptional() {
        return maxOptional;
    }

    public void setMaxOptional(int maxOptional) {
        this.maxOptional = maxOptional;
    }

    public String getSubjectsPassedReq() {
        return subjectsPassedReq;
    }

    public void setSubjectsPassedReq(String subjectsPassedReq) {
        this.subjectsPassedReq = subjectsPassedReq;
    }

    public int getMinOptional() {
        return minOptional;
    }

    public void setMinOptional(int minOptional) {
        this.minOptional = minOptional;
    }

    /*
    public __ createSubject() {

    }

    public __ createAcademicYear() {

    }

    public __ setCoreSubjects() {

    }

    public __ createTeacherAccount() {

    }

    public __ updateStudentYear() {

    }

    public __ removeTeacherAccount() {

    }

    public __ assignTeacherToSubject() {

    }

    public __ removeTeacherFromSubject() {

    }

    public __ setExamSeries() {

    }

    public __ setOptionalSubjectLimits() {

    }

    public __ setSubjectPassMark() {

    }

    public __ setCertificateRequirements() {

    }

    public __ createStudentAccount() {

    }

    public __ viewStudentCurriculum() {

    }

    public __ removeStudentAccount() {

    }

    public __ viewIncompleteCurricula() {

    }

    public __ filterStudents() {

    }

    public __ resetPassword() {



    }

    public __ checkApplicationStatus() {

    }
    */
}