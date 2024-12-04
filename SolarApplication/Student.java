import java.util.ArrayList;

public class Student extends UserInfo {

    private final String studentID;

    private ArrayList<Subject> subjects;
    private String firstname, surname, merit, demerit, schoolYear;
    private boolean certificate;

    public Student(String userId, String email, String schoolId, String firstname, String surname, String merit, String demerit, boolean certificate, String schoolYear, ArrayList<Subject> subjects) {
        super(userId, Role.STUDENT, email, schoolId, firstname, surname);
        this.studentID = userId;
        this.firstname = firstname;
        this.surname = surname;
        this.merit = merit;
        this.demerit = demerit;
        this.certificate = certificate;
        this.schoolYear = schoolYear;
        this.subjects = subjects;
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

    public boolean getCertificate() {
        return certificate;
    }

    public void setCertificate(boolean certificate) {
        this.certificate = certificate;
    }

    public String getSchoolYear() {
        return schoolYear;
    }

    public void setSchoolYear(String schoolYear) {
        this.schoolYear = schoolYear;
    }

    public String getStudentID() {
        return studentID;
    }

}
