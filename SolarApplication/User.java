public class User {

    String username;
    String encryptedPassword;
    Role role;

    public User(String username, String password, Role role) {
        this.username = username;
        this.encryptedPassword = HashPassword.hash(password);
        this.role = role;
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

    private String hashPassword(String password){
        try {

        }
    }

    protected void setRole(Role role){
        this.role = role;
    }
}