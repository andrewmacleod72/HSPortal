//Imports

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
import java.util.ArrayList;

import repos.StudentRepo;
import repos.TeacherRepo;
import repos.UserRepo;

public class Controller {
    private String username, password;

    UserRepo userRepo = new UserRepo();
    StudentRepo studentRepo = new StudentRepo();
    TeacherRepo teacherRepo = new TeacherRepo();

    ArrayList<User> users = new ArrayList<>();
    LoginScreen loginScreen;
    Scanner sc = new Scanner(System.in);

    public Controller() {
//        Boolean test = database.signUpSchool("Boclair Academy", "72 School Avenue", "07527162356", "BoclairAcademy@school.com", "boclair123");
//        System.out.println(test);
        SwingUtilities.invokeLater(() -> {
            loginScreen = new LoginScreen();
            loginScreen.getLoginButton().addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    validateLogin();
                }
            });
//          System.out.println("Student object: " + s);
            ArrayList<Subject> subjects = new ArrayList<>();
            subjects.add(new Subject(444,true,"Maths", 100, 50, "100", false));
            subjects.add(new Subject(555,true,"English", 100, 70, "100", false));
            subjects.add(new Subject(472,false,"Computer Science", 100, 50, "100", true));
            subjects.add(new Subject(100,false,"PhysicsA", 100, 50, "100", false));
            subjects.add(new Subject(101,false,"PhysicsB", 100, 50, "100", false));
            subjects.add(new Subject(102,false,"PhysicsC", 100, 50, "100", false));


            Teacher t = new Teacher("25","12345", User.Role.TEACHER, "T@tmail.com","1","12/03/1988", teacherRepo.getFirstName("25"), teacherRepo.getSurname("25"), subjects);
            TeacherScreen ts = new TeacherScreen(t, subjects);
        });
    }

    public void validateLogin() {
        String userId = loginScreen.getUsernameField().getText();
        char[] passwordA = loginScreen.getPasswordField().getPassword();
        String password = new String(passwordA);
        String role;
        boolean valid;
        boolean validUsername, validPassword = false;
        if (userId.isEmpty() || userId.equals("Enter your username")) {
            loginScreen.printInvalidUsername();
        } else {
            if (userRepo.validateUsername(userId)) {
                validUsername = true;
                System.out.println("Username is valid");
                if (password.isEmpty() || password.equals("Enter your password")) {
                    loginScreen.printInvalidPassword();
                } else {
                    //password not null:
                    if (userRepo.validatePassword(password,userId)) {
                        //valid password
                        validPassword = true;
                    } else {
                        loginScreen.printInvalidPassword();
                    }
                }
                if (validPassword) {
//                    4
//                    Albatros09
                    System.out.println(userId + " is valid");
                    System.out.println(password + " is their password");
                    role = userRepo.getRole(userId);
                    User.Role roleS;
                    switch (role) {
                        case "Student":
                            //TESTING REMOVE LATER
                            String studentId = userId;
                            System.out.println("Student detected");

                            //test data
                            System.out.println("Firstname: " + studentRepo.getFirstName(studentId));
                            System.out.println("Lastname: " + studentRepo.getLastName(studentId));
                            System.out.println("Address: " + userRepo.getAddress(studentId));
                            System.out.println("Merits: " + studentRepo.getMerit(studentId));
                            System.out.println("Demerits: " + studentRepo.getDemerit(studentId));
                            System.out.println("Subjects: " + studentRepo.viewCurriculum(studentId));

                            roleS = User.Role.valueOf(userRepo.getRole(studentId).toUpperCase());
                            ArrayList<Subject> subjects = new ArrayList<>();
                            subjects.add(new Subject(444,true,"Maths", 100, 50, "100", false));
                            subjects.add(new Subject(555,true,"English", 100, 70, "100", false));
                            subjects.add(new Subject(472,false,"Computer Science", 100, 50, "100", true));
                            subjects.add(new Subject(100,false,"PhysicsA", 100, 50, "100", false));
                            subjects.add(new Subject(101,false,"PhysicsB", 100, 50, "100", false));
                            subjects.add(new Subject(102,false,"PhysicsC", 100, 50, "100", false));
                            Student student = new Student(studentId,password, roleS, userRepo.getEmail(studentId), userRepo.getSchoolID(studentId), "EXAMPLE", "ABC" , "1", "2", subjects);
                            StudentScreen s = new StudentScreen(student, subjects);
                            break;
                        case "Teacher":
                            System.out.println("Teacher detected");
                            /*
                            roleS = User.Role.valueOf(database.getRole(username).toUpperCase());
                            Teacher teacher = new Teacher(username,password, roleS, database.getEmail(username), database.getSchoolID(username), "01/01/2004" );
                            TeacherScreen t = new TeacherScreen(teacher);
                            break;

                             */
                    }
                }

            } else {
                loginScreen.printInvalidUsername();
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

*/
 }