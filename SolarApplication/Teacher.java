import java.util.ArrayList;

public class Teacher extends UserInfo {

    private final String teacherId;
    private String dob, firstname, surname;
    ArrayList<TeacherClass> teacherClassList;
    public Teacher(String userId, String email, String schoolId, String dob, String firstname, String surname, ArrayList<TeacherClass> teacherClassList) {
        super(userId, email, schoolId, firstname, surname);
        this.teacherId = String.valueOf(userId);
        this.dob = dob;
        this.firstname = firstname;
        this.surname = surname;
        this.teacherClassList = teacherClassList;
    }

    public ArrayList<TeacherClass> getTeacherClassList() {
        return teacherClassList;
    }

    public void setTeacherClassList(ArrayList<TeacherClass> teacherClassList) {
        this.teacherClassList = teacherClassList;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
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
}