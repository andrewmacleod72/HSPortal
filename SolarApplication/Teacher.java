import java.util.ArrayList;

public class Teacher extends UserInfo {

    private final String teacherId;
    private String dob;

    public Teacher(String userId, String password, Role role, String email, String schoolId, String dob, String firstname, String surname, ArrayList<Subject> subjects) {
        super(userId, password, Role.TEACHER, email, schoolId, firstname, surname, subjects);
        this.teacherId = String.valueOf(userId);
        this.dob = dob;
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


}