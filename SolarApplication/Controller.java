//Imports

import repos.SchoolManagerRepo;
import repos.StudentRepo;
import repos.TeacherRepo;
import repos.UserRepo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Scanner;

public class Controller {
    private String username, password;

    UserRepo userRepo = new UserRepo();
    ControllerTest.MockStudentRepo studentRepo = new StudentRepo();
    TeacherRepo teacherRepo = new TeacherRepo();
    SchoolManagerRepo managerRepo = new SchoolManagerRepo();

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
                    if (userRepo.validatePassword(password, userId)) {
                        //valid password
                        validPassword = true;
                    } else {
                        loginScreen.printInvalidPassword();
                    }
                }
                if (validPassword) {
//                    4
//                    Albatros09
                    loginScreen.close();
                    System.out.println(userId + " is valid");
                    System.out.println(password + " is their password");
                    role = userRepo.getRole(userId);

                    ArrayList<Subject> subjects = new ArrayList<>();
                    subjects.add(new Subject(444, true, "Maths", 100, 50, "100", false, 100));
                    subjects.add(new Subject(555, true, "English", 100, 70, "100", false, 98));
                    subjects.add(new Subject(472, false, "Computer Science", 100, 50, "100", true, 97));
                    subjects.add(new Subject(100, false, "PhysicsA", 100, 50, "100", false, 100));
                    subjects.add(new Subject(101, false, "PhysicsB", 100, 50, "100", false, 75));
                    subjects.add(new Subject(102, false, "PhysicsC", 100, 50, "100", false, 80));

                    User.Role roleS;

                    switch (role) {
                        case "Student":
                            //TESTING REMOVE LATER
                            String studentId = userId;
                            System.out.println("Student detected");

                            //test data
                            System.out.println("Firstname: " + studentRepo.getFirstname(studentId));
                            System.out.println("Lastname: " + studentRepo.getSurname(studentId));
                            System.out.println("Address: " + userRepo.getAddress(studentId));
                            System.out.println("Merits: " + studentRepo.getMerit(studentId));
                            System.out.println("Demerits: " + studentRepo.getDemerit(studentId));
                            System.out.println("Subjects: " + studentRepo.viewCurriculum(studentId));

                            roleS = User.Role.valueOf(userRepo.getRole(studentId).toUpperCase());
                            Student student = new Student(studentId, roleS, userRepo.getEmail(studentId), userRepo.getSchoolID(studentId), studentRepo.getFirstname(studentId), studentRepo.getSurname(studentId), studentRepo.getMerit(studentId), studentRepo.getDemerit(studentId), subjects);
                            StudentScreen s = new StudentScreen(student, subjects);
                            break;

                        case "Teacher":
                            System.out.println("Teacher detected");

                            String teacherId = userId;

                            roleS = User.Role.valueOf(userRepo.getRole(teacherId).toUpperCase());
                            Teacher t = new Teacher(teacherId, roleS, userRepo.getEmail(teacherId), userRepo.getSchoolID(teacherId), teacherRepo.getDOB(teacherId), teacherRepo.getFirstname(teacherId), teacherRepo.getSurname(teacherId), subjects);
                            TeacherScreen ts = new TeacherScreen(t, subjects);
                            break;

                        case "Manager"    :
                            System.out.println("Manager detected");

                            String schoolId = userId;
                            roleS = User.Role.valueOf(userRepo.getRole(schoolId).toUpperCase());
                            SchoolManager m = new SchoolManager(schoolId, managerRepo.getEmail(schoolId), managerRepo.getSchoolName(schoolId), managerRepo.getStatus(schoolId), managerRepo.getPhoneNumber(schoolId), managerRepo.getAddress(schoolId), managerRepo.getOptionalSubjectsMax(schoolId), managerRepo.getOptionalSubjectsMin(schoolId), managerRepo.getSubjectPassedReq(schoolId));
                            //ManagerScreen ms = new ManagerScreen(m);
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