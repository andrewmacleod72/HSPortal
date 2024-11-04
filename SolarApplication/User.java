public class User {

    String userId;
    String username;
    String encryptedPassword;
    Role role;
    String email;
    String schoolId;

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

    protected String getUsername(){
        return username;
    }

    protected void setUsername(String username){
        this.username = username;
    }

    protected String getPassword(){
        return encryptedPassword;
    }

    protected void updatePassword(String password){
        this.encryptedPassword = HashPassword.hash(password); // Hash the new password
    }

    protected Role getRole(){
        return role;
    }

    protected void setRole(Role role){
        this.role = role;
    }
}