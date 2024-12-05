import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import repos.*;

import javax.swing.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest {


    private String username, password;

    private Controller controller;
    private MockUserRepo UserRepo;
    private MockStudentRepo studentRepo;
    private MockTeacherRepo teacherRepo;
    private MockSchoolManagerRepo managerRepo;
    private MockLoginScreen loginScreen;

    @BeforeEach
    public void setUp() {
        UserRepo = new MockUserRepo();
        studentRepo = new MockStudentRepo();
        teacherRepo = new MockTeacherRepo();
        managerRepo = new MockSchoolManagerRepo();
        loginScreen = new MockLoginScreen();

        controller = new Controller();
        UserRepo userRepo = new UserRepo();
       SubjectRepo subjectRepo = new SubjectRepo();
       TeacherRepo teacherRepo = new TeacherRepo();
       SchoolManagerRepo schoolRepo = new SchoolManagerRepo();
        AttendanceRepo attendanceRepo = new AttendanceRepo();
        TeachingMaterialRepo teachingMaterialRepo = new TeachingMaterialRepo();


        controller.loginScreen = loginScreen;
    }

    @Test
    public void testValidateLogin_ValidUsernameAndPassword() {
        // Arrange
        loginScreen.setUsername("4");
        loginScreen.setPassword("12345");
        UserRepo.validateUsername("4");
        UserRepo.validatePassword("12345" , "4");

        // Act
        controller.validateLogin();

        // Assert
        assertTrue(loginScreen.isClosed());
        assertFalse(loginScreen.isInvalidUsernamePrinted());
        assertFalse(loginScreen.isInvalidPasswordPrinted());
    }

    @Test
    public void testValidateLogin_InvalidUsername() {
        // Arrange
        loginScreen.setUsername("12456754");
        loginScreen.setPassword("invalid");
        UserRepo.validateUsername("12456754 ");

        // Act
        controller.validateLogin();

        // Assert
        assertFalse(loginScreen.isClosed());
        assertTrue(loginScreen.isInvalidUsernamePrinted());
        assertFalse(loginScreen.isInvalidPasswordPrinted());
    }

    @Test
    public void testValidateLogin_InvalidPassword() {
        // Arrange
        loginScreen.setUsername("4 ");
        loginScreen.setPassword("12345");
        UserRepo.validateUsername("4 ");
        UserRepo.validatePassword("validPassword" , "4");

        // Act
        controller.validateLogin();

        // Assert
        assertFalse(loginScreen.isClosed());
        assertFalse(loginScreen.isInvalidUsernamePrinted());
        assertTrue(loginScreen.isInvalidPasswordPrinted());
    }

    // Mock classes for testing
    @Nested
    class MockUserRepo extends UserRepo {
        private String validUsername;
        private String validPassword;

        public void setValidUsername(String username) {
            this.validUsername = username;
        }

        public void setValidPassword(String password) {
            this.validPassword = password;
        }

        @Override
        public boolean validateUsername(String username) {
            return username.equals(validUsername);
        }

        @Override
        public boolean validatePassword(String password, String username) {
            return password.equals(validPassword);
        }

        @Override
        public String getRole(String username) {
            return "Student"; // or "Teacher", "Manager" based on your test case
        }
    }

    private static class MockStudentRepo extends StudentRepo {
        // Implement any necessary methods for testing
    }

    private static class MockTeacherRepo extends TeacherRepo {
        // Implement any necessary methods for testing
    }

    private static class MockSchoolManagerRepo extends SchoolManagerRepo {
        // Implement any necessary methods for testing
    }

    private static class MockLoginScreen extends LoginScreen {
        private String username;
        private String password;
        private boolean closed = false;
        private boolean invalidUsernamePrinted = false;
        private boolean invalidPasswordPrinted = false;

        public void setUsername(String username) {
            this.username = username;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        @Override
        public JTextField getUsernameField() {
            return new JTextField(username);
        }

        @Override
        public JPasswordField getPasswordField() {
            return new JPasswordField(password);
        }

        @Override
        public void close() {
            closed = true;
        }

        @Override
        public void printInvalidUsername() {
            invalidUsernamePrinted = true;
        }

        @Override
        public void printInvalidPassword() {
            invalidPasswordPrinted = true;
        }

        public boolean isClosed() {
            return closed;
        }

        public boolean isInvalidUsernamePrinted() {
            return invalidUsernamePrinted;
        }

        public boolean isInvalidPasswordPrinted() {
            return invalidPasswordPrinted;
        }
    }
}