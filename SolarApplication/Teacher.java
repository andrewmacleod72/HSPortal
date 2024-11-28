public class Teacher extends User {

    private final String teacherId;
    private String dob;

    public Teacher(String userId, String password, Role role, String email, String schoolId, String dob, String firstname, String surname, String schoolName) {
        super(userId, password, email, schoolId, Role.TEACHER, firstname, surname, schoolName);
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