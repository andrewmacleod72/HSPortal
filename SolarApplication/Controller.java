//Imports
import java.sql.*;
import java.util.Scanner;
import java.util.ArrayList;

public class Controller {

    public static void main(String[] args) {

        Controller controller = new Controller();
        //controller.addUser("john", "abc", User.Role.STUDENT);
        //controller.login();
        controller.authenticateUser("jconsidine22", "Albatros09");
    }

    ArrayList<User> users = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public boolean authenticateUser(String username, String password) {
        String query = "SELECT * FROM Users WHERE Username = ? AND Password = ?";

        try (
                Connection connection = DbConnect.getMysqlConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            System.err.println("Error during user authentication: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public void addUser(String username, String password, User.Role role) {
        //User.Role defaultRole = User.Role.STUDENT;
        User newUser = new User(username, password, role);
        users.add(newUser);
    }

    public User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public void login(){
        System.out.println("Enter Username: ");
        String username = sc.nextLine();
        System.out.println("Enter Password: ");
        String password = sc.nextLine();
        if (validateLogin(username, password)){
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