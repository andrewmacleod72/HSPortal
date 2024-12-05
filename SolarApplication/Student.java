import java.util.ArrayList;

public class Student extends UserInfo {

    private final String studentID;

    private ArrayList<Subject> subjects;
    private String firstname, surname, merit, demerit, schoolYear;
    Boolean earnedCertificate;

    //TODO add certificate Qualified
    public Student(String userId, String email, String schoolId, String firstname, String surname, String merit, String demerit, ArrayList<Subject> subjects, Boolean earnedCertificate, String schoolYear) {
        super(userId, email, schoolId, firstname, surname);
        this.studentID = userId;
        this.firstname = firstname;
        this.surname = surname;
        this.merit = merit;
        this.demerit = demerit;
        this.subjects = subjects;
        this.earnedCertificate = earnedCertificate;
        this.schoolYear = schoolYear;
    }


    public String getSchoolYear() {
        return schoolYear;
    }

    public void setSchoolYear(String schoolYear) {
        this.schoolYear = schoolYear;
    }

    public Boolean getEarnedCertificate() {
        return earnedCertificate;
    }

    public void setEarnedCertificate(Boolean earnedCertificate) {
        this.earnedCertificate = earnedCertificate;
    }

    public ArrayList<Subject> getPendingSubjects() {
       ArrayList<Subject> pendingSubjects = new ArrayList<>();
       for (Subject s:subjects) {
           if (s.isPending()) {
               pendingSubjects.add(s);
           }
       }
        return pendingSubjects;

    }
    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(ArrayList<Subject> subjects) {
        this.subjects = subjects;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getMerit() {
        return merit;
    }

    public void setMerit(String merit) {
        this.merit = merit;
    }

    public String getDemerit() {
        return demerit;
    }

    public void setDemerit(String demerit) {
        this.demerit = demerit;
    }

    public String getStudentID() {
        return studentID;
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
