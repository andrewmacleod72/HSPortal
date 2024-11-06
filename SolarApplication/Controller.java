//Imports
import java.util.Scanner;
import java.util.ArrayList;
import java.sql.*;

public class Controller {

    public static void main(String[] args) {

        Controller controller = new Controller();
//        controller.addUser("john", "abc", User.Role.STUDENT, "john@example.com", "school123");
//        controller.login();
        controller.testDB();
    }

    ArrayList<User> users = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addUser(String username, String password, User.Role role, String email, String schoolId) {
        //User.Role defaultRole = User.Role.STUDENT;
        String userId = username;
        User newUser = new User(userId, username, password, role, email, schoolId);
        users.add(newUser);
    }

    public void testDB() {
        Connection conn = DbConnect.getMysqlConnection();
        if (conn != null) {
            System.out.println("Connection test passed.");
        } else {
            System.out.println("Connection test failed.");
        }
    }

    public User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public void login() {
        System.out.println("Enter Username: ");
        String username = sc.nextLine();
        System.out.println("Enter Password: ");
        String password = sc.nextLine();
        if (validateLogin(username, password)) {
            System.out.println("You are logged in!");
            //CAll function that displays correct gui for corresponding role.
        } else {
            System.out.println("Invalid username or password!");
        }
    }

    public boolean validateLogin(String username, String password) {
        User user = findUser(username);
        if (user != null && HashPassword.hash(password).equals(user.getPassword())) { // Hash entered password for comparison
            return true;
        }
        return false;
    }
}