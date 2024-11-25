public class User {

    protected String userId;         // This will serve as both userId and username
    protected String encryptedPassword, firstname, surname, schoolName;
    protected String email;
    protected String schoolId;
    protected Role role;

    public User(String userId, String password, String email, String schoolId, Role role, String firstname, String surname, String schoolName) {
        this.userId = userId;
        this.encryptedPassword = HashPassword.hash(password);
        this.email = email;
        this.schoolId = schoolId;
        this.role = role;
        this.firstname = firstname;
        this.surname = surname;
        this.schoolName = schoolName;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public void setEncryptedPassword(String encryptedPassword) {
        this.encryptedPassword = encryptedPassword;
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

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getHashedPassword() {
        return encryptedPassword;
    }

    public void updatePassword(String password) {
        this.encryptedPassword = HashPassword.hash(password);
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public enum Role {
        ADMIN,
        MANAGER,
        TEACHER,
        STUDENT
    }
}