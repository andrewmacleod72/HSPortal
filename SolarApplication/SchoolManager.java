public class SchoolManager extends User {


    public SchoolManager(String username, String password, String email, String schoolId) {
        super(username, password, email);
        this.schoolId = schoolId;
    }

    public boolean createSubject(Subject subjectDetails) {
        // Implementation here
        return false;
    }

    public boolean createAcademicYear(int year) {
        // Implementation here
        return false;
    }

    public __ setCoreSubjects(List<String> subjectIds) {

    }

    public __ createTeacherAccount(Teacher teacherDetails) {

    }

    public __ updateStudentYear(String studentId, int newYear) {

    }

    public __ removeTeacherAccount(String teacherId) {

    }

    public __ assignTeacherToSubject(String teacherId, String subjectId) {

    }

    public __ removeTeacherFromSubject(String teacherId, String subjectId) {
        // Implementation here
        return false;
    }

    public __ setExamSeries(String subjectId, int seriesCount) {
        // Implementation here
    }

    public void setOptionalSubjectLimits(int minSubjects, int maxSubjects) {
        // Implementation here
    }

    public void setSubjectPassMark(String subjectId, int passMark, int maxMark) {
        // Implementation here
    }

    public void setCertificateRequirements(int requiredPassedSubjects) {
        // Implementation here
    }

    public boolean createStudentAccount(Student studentDetails) {
        // Implementation here
        return false;
    }

    public List<Subject> viewStudentCurriculum(String studentId) {
        // Implementation here
        return null;
    }

    public boolean removeStudentAccount(String studentId) {
        // Implementation here
        return false;
    }

    public List<Student> viewIncompleteCurricula() {
        // Implementation here
        return null;
    }

    public List<Student> filterStudents(Map<String, Object> criteria) {
        // Implementation here
        return null;
    }

    public boolean resetPassword(String userId) {
        // Implementation here
        return false;
    }

    public ApplicationStatus checkApplicationStatus() {
        // Implementation here
        return null;
    }

    // Getter for schoolId
    public String getSchoolId() {
        return schoolId;
    }
}