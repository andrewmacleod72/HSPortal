//Imports
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
import java.util.ArrayList;
import java.sql.*;

public class Controller {
    private String username, password;
    DbConnect database = new DbConnect();


    //  static Connection sqlConn = DbConnect.getMysqlConnection(); // database connection (possibly not needed)
    ArrayList<User> users = new ArrayList<>();
    LoginScreen loginScreen;
    Scanner sc = new Scanner(System.in);

    public Controller() {
        SwingUtilities.invokeLater(() -> {
//            this.database = database;
            loginScreen = new LoginScreen();
            loginScreen.getLoginButton().addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    validateLogin();
                }
            });
            //System.out.println("Student object: " + s);
        });
    }

    public void validateLogin() {
        String username = loginScreen.getUsernameField().getText();
        char[] password = loginScreen.getPasswordField().getPassword();
        boolean valid;
        boolean validUsername;
        if (username.isEmpty() || username.equals("Enter your username")) {
            loginScreen.printInvalidUsername();
        } else {
            if (database.validateUsername(username)) {
                validUsername = true;
                System.out.println("Username is valid");
//                if (password.isEmpty() || password.equals("Enter your username")) {
//                    loginScreen.printInvalidUsername();
//            }
                //if valid
                System.out.println(username + " is valid");
                System.out.println(database.getRole(username));

            }

        }
    }
/*
            if (password == null) {
               valid = false;
               loginScreen.printInvalidPassword();
            } else {
                label2.setText("Password: " + password);
                foregroundP.add(label2);
            }
            valid = DbConnect.validateUsername(loginScreen.getUsername());


        }


        boolean signinSuccess = signup(username, email, password, retypePassword);
        if (signinSuccess) {
            // show feedback to the user
            JOptionPane.showMessageDialog(null, "User " + vSignup.getUsernameTxt().getText() +
                    " signed up successfully!", "Info.", JOptionPane.INFORMATION_MESSAGE);
            // clear text fields for the next sing-up operation
            vSignup.clearTxts();
        } else {JOptionPane.showMessageDialog(null, "User " + vSignup.getUsernameTxt().getText() +
                " Error: signing up was unsuccessful", "Error", JOptionPane.ERROR_MESSAGE);}

        if () {
            //username valid:
            if (DbConnect.validatePassword(loginScreen.getPassword(), loginScreen.getUsername())) {

            }




        } else {
            //username failed:
        }









        }

        //function gets called in the login screen GUI
        //returns false if login was unsuccessful or true if it was successful

/*
    public static void handleLogin(String username, String password) {
        SwingUtilities.invokeLater(() -> {
            s = new Student(10000, "password123", User.Role.STUDENT, "example@email.com", "001" , "Joe", "Bob", 50, 20);
            ArrayList<Subject> subjects = new ArrayList<>();
            subjects.add(new Subject(444,true,"Maths", 100, 50, "100", false));
            subjects.add(new Subject(555,true,"English", 100, 70, "100", false));
            subjects.add(new Subject(472,false,"Computer Science", 100, 50, "100", true));
            subjects.add(new Subject(100,false,"PhysicsA", 100, 50, "100", false));
            subjects.add(new Subject(101,false,"PhysicsB", 100, 50, "100", false));
            subjects.add(new Subject(102,false,"PhysicsC", 100, 50, "100", false));

            StudentScreen gui = new StudentScreen(s, subjects);
           // TeacherScreen gui2 = new TeacherScreen();

        });
    }


 */
 /*
    public boolean validate_password(String password) {
        this.password = password;
        //testing
        return password.equals("password");

    }

    public boolean validate_username(String username) {
        this.username = username;
        //testing
        return username.equals("Bob");
    }
        //validate all details using database calls below...

        /*pseudocode :
        if (user.type = student) {
            StudentScreen gui = new StudentScreen(PASS DATABASE INFO);
        } else if (user.type = teacher) {
            TeacherScreen gui = new TeacherScreen(PASS DATABASE INFO);
        } else if ....



        */

        /*
    public void addUser(int userId, String password, User.Role role, String email, String schoolId, String firstName, String lastName, String schoolName, String status, String phoneNumber, String address, int maxOptional, String subjectsPassedReq, int minOptional) {
        User baseUser = new User(userId, password, email, schoolId, role);
        User newUser;
        switch (role) {
            case STUDENT:
                /*
                newUser = new Student(baseUser.getUserId(), password, baseUser.getRole(), baseUser.getEmail(),
                        baseUser.getSchoolId(), firstName, lastName);



                //TODO REMOVE
                newUser = new Teacher(baseUser.getUserId(), password, role, baseUser.getEmail(),
                        baseUser.getSchoolId(), "01-01-1980");
                break;

            case TEACHER:
                newUser = new Teacher(baseUser.getUserId(), password, role, baseUser.getEmail(),
                        baseUser.getSchoolId(), "01-01-1980");
                break;

            case MANAGER:
                newUser = new SchoolManager(baseUser.getUserId(), password, email, baseUser.getSchoolId(),
                        schoolName, status, phoneNumber, address, maxOptional,
                        subjectsPassedReq, minOptional);
                break;

            case ADMIN:
                newUser = baseUser;
                break;

            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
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



    public User findUser(int username) {
        for (User user : users) {
            if (user.getUserId() == username) {  // Corrected: use getUserId() instead of getUsername()
                return user;
            }
        }
        return null;
    }

   */
}