import java.util.ArrayList;

public class UserInfo extends User {

    private String firstname, surname;

    public UserInfo(String userId, String password, Role role, String email, String schoolId, String firstname, String surname, ArrayList<Subject> subjects) {
        super(userId, password, email, schoolId, role);
        this.firstname = firstname;
        this.surname = surname;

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