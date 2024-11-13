public class Student extends User {

    private final int studentID;
    private String firstname;
    private String lastname;
    private int meritC, demeritC;

    public Student(int userId, String password, Role role, String email, String schoolId, String firstname, String lastname, int meritC, int demeritC) {
        super(userId, password, email, schoolId, Role.STUDENT);
        this.studentID = userId;
        this.firstname = firstname;
        this.lastname = lastname;
        this.demeritC = demeritC;
        this.meritC = meritC;

    }

    public int getMeritC() {
        return meritC;
    }

    public int getDemeritC() {
        return demeritC;
    }

    public int getStudentID() {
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

    /*
        public __ viewCurriculum() {

        }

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
