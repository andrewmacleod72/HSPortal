public class Student extends User {

    private final String studentID;
    private String  merit, demerit;

    public Student(String userId, String password, Role role, String email, String schoolId, String firstname, String surname, String merit, String demerit, String schoolName) {
        super(userId, password, email, schoolId, Role.STUDENT, firstname, surname, schoolName);
        this.studentID = userId;
        this.merit = merit;
        this.demerit = demerit;
    }


    public void setMerit(String merit){
        this.merit = merit;
    }

    public void setDemerit(String demerit){
        this.demerit = demerit;
    }
    public String getMerit() {
        return merit;
    }

    public String getDemerit() {
        return demerit;
    }


    public String getStudentID() {
        return studentID;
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
