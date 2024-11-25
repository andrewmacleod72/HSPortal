//Imports
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
import java.util.ArrayList;
import java.sql.*; // delete?

public class Controller {
    private String username, password;
    DbConnect database = new DbConnect();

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

            loginScreen.getClearButton().addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    clear_login();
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

          //  Teacher t = new Teacher("25","12345", User.Role.TEACHER, "T@tmail.com","1","12/03/1988", "Jill", "Henderson");
          //  TeacherScreen ts = new TeacherScreen(t, subjects);
        });
    }

    public void clear_login(){
    loginScreen.clear_fields();
    }
    public void link_teacherSubjectYear(){
        /*
        SELECT CORRECT ROWS DEPENDING ON THE TEACHER ID:
        ArrayList<String> validRows = null;
        if (teacher_id == teacher_subject.getTeacherID()) {
            validRows.add(
        }

        if (t.id == teacher_subject.tId && subject.id == teacher_subject.sId) {
            return teacher_subject(TeacherSubjectId).getAcademicYear();
        }

         */

    }

    public void validateLogin() {
        String username = loginScreen.getUsernameField().getText();
        char[] passwordA = loginScreen.getPasswordField().getPassword();
        String password = new String(passwordA);
        String role;
        boolean valid;
        boolean validUsername, validPassword = false;
        if (username.isEmpty() || username.equals("Enter your username")) {
            loginScreen.printInvalidUsername();
        } else {
            if (database.validateUsername(username)) {
                validUsername = true;
                System.out.println("Username is valid");
                if (password.isEmpty() || password.equals("Enter your password")) {
                    loginScreen.printInvalidPassword();
                } else {
                    //password not null:
                    if (database.validatePassword(password,username)) {
                        //valid password
                        validPassword = true;
                    } else {
                        loginScreen.printInvalidPassword();
                    }
                }
                if (validPassword) {
                    System.out.println(username + " is valid");
                    System.out.println(password + " is their password");
                    System.out.println("Firstname: " + database.getFirstName(username));
                    System.out.println("Lastname: " + database.getLastName(username));
                    System.out.println("Address: " + database.getAddress(username));
                    System.out.println("Merits: " + database.getMerit(username));
                    System.out.println("Demerits: " + database.getDemerit(username));
                    System.out.println("Subjects: " + database.viewCurriculum(username));
                    role = database.getRole(username);
                    User.Role roleS;
                    switch (role) {
                        case "Student":
                            //TESTING REMOVE LATER
                            System.out.println("Student detected");
                            roleS = User.Role.valueOf(database.getRole(username).toUpperCase());
                            loginScreen.close();
                            ArrayList<Subject> subjects = new ArrayList<>();
                            subjects.add(new Subject(444,true,"Maths", 100, 50, "100", false));
                            subjects.add(new Subject(555,true,"English", 100, 70, "100", false));
                            subjects.add(new Subject(472,false,"Computer Science", 100, 50, "100", true));
                            subjects.add(new Subject(100,false,"PhysicsA", 100, 50, "100", false));
                            subjects.add(new Subject(101,false,"PhysicsB", 100, 50, "100", false));
                            subjects.add(new Subject(102,false,"PhysicsC", 100, 50, "100", false));
                            Student student = new Student(username,password, roleS, database.getEmail(username), database.getSchoolID(username), database.getFirstName(username), database.getLastName(username), database.getMerit(username),database.getDemerit(username), "SCHOOL PENDING");
                            StudentScreen s = new StudentScreen(student, subjects);
                            break;
                        case "Teacher":
                            System.out.println("Teacher detected");
                            ArrayList<Subject> classList = new ArrayList<>();
                            loginScreen.close();
                            classList.add(new Subject(444,true,"Maths", 100, 50, "100", false));
                            classList.add(new Subject(555,true,"English", 100, 70, "100", false));
                            classList.add(new Subject(472,false,"Computer Science", 100, 50, "100", true));

                            roleS = User.Role.valueOf(database.getRole(username).toUpperCase());
                            Teacher teacher = new Teacher(username,password, roleS, database.getEmail(username), database.getSchoolID(username), "DOB PENDING", database.getFirstNameTeacher(username),database.getLastNameTeacher(username),"SCHOOL NAME PENDING" );
                            TeacherScreen t = new TeacherScreen(teacher, classList);
                            teacher_screen_functions(t);
                            break;


                    }
                }

            } else {
                loginScreen.printInvalidUsername();
            }

        }
    }

    public void teacher_screen_functions(TeacherScreen t) {
        t.getViewStudentList().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("View class list!");
              //  view_class_list("1");
            }
        });
    }

    public void view_class_list(String subject_id){
        ArrayList<Student> students;
        ArrayList<String> studentIdInClass = database.getStudentsInCurriculum(subject_id);

        for (int i = 0; i < studentIdInClass.size(); i++) {
            System.out.println(studentIdInClass.get(i));
        }

        /*
        get from curriculum => if (subject_id == curric.getSubjectId()) {
        return studentId;


         */
    }

    public ArrayList<String> getDetailsFromStudentId(String student_id) {
        ArrayList<String> details = new ArrayList<>();
        details.add(database.getFirstName(student_id));
        details.add(database.getLastName(student_id));
        details.add(student_id);
        return details;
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