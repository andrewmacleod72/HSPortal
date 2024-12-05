import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import repos.UserRepo;

import javax.swing.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest {



    private Controller controller;
    private MockUser Repo; UserRepo;
    private MockStudentRepo studentRepo;
    private MockTeacherRepo teacherRepo;
    private MockSchoolManagerRepo managerRepo;
    private MockLoginScreen loginScreen;

    @BeforeEach
    public void setUp() {
        UserRepo = new MockUser Repo();
        studentRepo = new MockStudentRepo();
        teacherRepo = new MockTeacherRepo();
        managerRepo = new MockSchoolManagerRepo();
        loginScreen = new MockLoginScreen();

        controller = new Controller();
        controller.userRepo = UserRepo;
        controller.studentRepo = studentRepo;
        controller.teacherRepo = teacherRepo;
        controller.managerRepo = managerRepo;
        controller.loginScreen = loginScreen;
    }

    @Test
    public void testValidateLogin_ValidUsernameAndPassword() {
        // Arrange
        loginScreen.setUsername("validUser ");
        loginScreen.setPassword("validPassword");
        UserRepo.setValidateUsername("validUser ");
        UserRepo.setValidatePassword("validPassword");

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
        loginScreen.setUsername("invalidUser ");
        loginScreen.setPassword("validPassword");
        UserRepo.setValidateUsername("validUser ");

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
        loginScreen.setUsername("validUser ");
        loginScreen.setPassword("invalidPassword");
        UserRepo.setValidateUsername("validUser ");
        UserRepo.setValidatePassword("validPassword");

        // Act
        controller.validateLogin();

        // Assert
        assertFalse(loginScreen.isClosed());
        assertFalse(loginScreen.isInvalidUsernamePrinted());
        assertTrue(loginScreen.isInvalidPasswordPrinted());
    }

    // Mock classes for testing
    @Nested
    public static class MockUser Repo extends UserRepo {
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