public class User {

    String username;
    String password;
    Role role;

    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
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
        return password;
    }

    protected void updatePassword(String password){
        this.password = password;
    }

    protected Role getRole(){
        return role;
    }

    protected void setRole(Role role){
        this.role = role;
    }
}