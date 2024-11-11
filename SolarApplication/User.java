public class User {

    private int userId;         // This will serve as both userId and username
    private String encryptedPassword;
    private String email;
    private String schoolId;
    private Role role;

    public User(int userId, String password, String email, String schoolId, Role role) {
        this.userId = userId;
        this.encryptedPassword = HashPassword.hash(password);
        this.email = email;
        this.schoolId = schoolId;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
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