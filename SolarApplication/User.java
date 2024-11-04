public class User {

    private String userId;
    private String username;
    private String encryptedPassword;
    private Role role;
    private String email;
    private String schoolId;

    public User(String userId, String username, String password, Role role, String email, String schoolId) {
        this.userId = userId;
        this.username = username;
        this.encryptedPassword = HashPassword.hash(password);
        this.role = role;
        this.email = email;
        this.schoolId = schoolId;
    }

    public enum Role {
        ADMIN,
        MANAGER,
        TEACHER,
        STUDENT
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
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
}