import java.util.ArrayList;

public class SchoolManager extends User {

    private final String schoolId;
    private String schoolName;
    private boolean status;
    private String phoneNumber;
    private String address;
    private int maxOptional;
    private int subjectsPassedReq;
    private int minOptional;

    ArrayList<Student> allStudents, waitingResetS;
    ArrayList<Teacher> allTeachers, waitingResetT;
    ArrayList<Subject> allSubjects;

    public SchoolManager(String userId, String email,
                         String schoolName, boolean status, String phoneNumber, String address,
                         int maxOptional, int minOptional, int subjectsPassedReq, ArrayList<Student> allStudents,
                         ArrayList<Teacher> allTeachers, ArrayList<Subject> allSubjects, ArrayList<Student> waitingResetS, ArrayList<Teacher> waitingResetT) {
        super(userId, email, userId);
        this.schoolId = String.valueOf(userId);
        this.schoolName = schoolName;
        this.status = status;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.maxOptional = maxOptional;
        this.subjectsPassedReq = subjectsPassedReq;
        this.minOptional = minOptional;
        this.allStudents = allStudents;
        this.allTeachers = allTeachers;
        this.allSubjects = allSubjects;
        this.waitingResetS = waitingResetS;
        this.waitingResetT = waitingResetT;
    }

    public ArrayList<Teacher> getWaitingResetT() {
        return waitingResetT;
    }

    public void setWaitingResetT(ArrayList<Teacher> waitingResetT) {
        this.waitingResetT = waitingResetT;
    }

    public ArrayList<Student> getWaitingResetS() {
        return waitingResetS;
    }

    public void setWaitingResetS(ArrayList<Student> waitingReset) {
        this.waitingResetS = waitingReset;
    }

    public void setSubjectsPassedReq(int subjectsPassedReq) {
        this.subjectsPassedReq = subjectsPassedReq;
    }

    public ArrayList<Student> getAllStudents() {
        return allStudents;
    }

    public void setAllStudents(ArrayList<Student> allStudents) {
        this.allStudents = allStudents;
    }

    public ArrayList<Teacher> getAllTeachers() {
        return allTeachers;
    }

    public void setAllTeachers(ArrayList<Teacher> allTeachers) {
        this.allTeachers = allTeachers;
    }

    public ArrayList<Subject> getAllSubjects() {
        return allSubjects;
    }

    public void setAllSubjects(ArrayList<Subject> allSubjects) {
        this.allSubjects = allSubjects;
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

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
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

    public Integer getSubjectsPassedReq() {
        return subjectsPassedReq;
    }

    public void setSubjectsPassedReq(Integer subjectsPassedReq) {
        this.subjectsPassedReq = subjectsPassedReq;
    }

    public int getMinOptional() {
        return minOptional;
    }

    public void setMinOptional(int minOptional) {
        this.minOptional = minOptional;
    }

    public boolean isStatus() {
        return status;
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