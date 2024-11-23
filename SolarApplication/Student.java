public class Student extends User {

    private final String studentID;
    private String firstname;
    private String lastname;

    public Student(String userId, String password, Role role, String email, String schoolId, String firstname, String lastname) {
        super(userId, password, email, schoolId, Role.STUDENT);
        this.studentID = userId;
        this.firstname = firstname;
        this.lastname = lastname;

    }

    public String getStudentID() {
        return studentID;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void viewCurriculum(String studentID) {

        }

        /*
        public __ recordAttendance(String subjectId) {

        }

        public __ downloadMaterials(String subjectId) {

        }

        public __ checkCertQualifications() {


        }

        public __ chooseSubjects() {

        }

        public __ viewMeritsAndDemerits() {

        }
    */
}
