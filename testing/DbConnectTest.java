import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class DbConnectTest {

    private DbConnect dbConnect;

    @BeforeEach
    public void setUp() {
        dbConnect = new DbConnect();
    }

    @Test
    public void testValidateUsername_ValidUser () {
        String userID = "1000 "; // Replace with an actual user ID in your test database
        boolean result = dbConnect.validateUsername(userID);
        assertTrue(result, "Expected user to be valid");
    }

    @Test
    public void testValidateUsername_InvalidUser () {
        String userID = "234567654 "; // Replace with a non-existent user ID
        boolean result = dbConnect.validateUsername(userID);
        assertFalse(result, "Expected user to be invalid");
    }

    @Test
    public void testValidatePassword_ValidCredentials() {
        String userID = "1000 "; // Replace with an actual user ID
        String password = "12345"; // Replace with the correct password
        boolean result = dbConnect.validatePassword(password, userID);
        assertTrue(result, "Expected password to be valid for the user");
    }

    @Test
    public void testValidatePassword_InvalidCredentials() {
        String userID = "12345 "; // Replace with an actual user ID
        String password = "fdbxfb"; // Replace with an incorrect password
        boolean result = dbConnect.validatePassword(password, userID);
        assertFalse(result, "Expected password to be invalid for the user");
    }

    @Test
    public void testExecuteQuery_ValidQuery() {
        String query = "SELECT Role FROM User WHERE UserID = '1000 '"; // Replace with an actual user ID
        String result = dbConnect.executeQuery(query, "Role");
        assertNotNull(result, "Expected a valid role to be returned");
    }

    @Test
    public void testExecuteQuery_NoResult() {
        String query = "SELECT Role FROM User WHERE UserID = '234534535 '"; // Replace with a non-existent user ID
        String result = dbConnect.executeQuery(query, "Role");
        assertNull(result, "Expected no role to be returned for a non-existent user");
    }

    @Test
    public void testSignUpSchool_Success() {
        String schoolName = "Test School";
        String address = "123 Test St";
        String phone = "1234567890";
        String email = "test@school.com";
        String password = "password";

        boolean result = dbConnect.signUpSchool(schoolName, address, phone, email, password);
        assertTrue(result, "Expected school sign-up to be successful");
    }

    @Test
    public void testGetRole_ValidUser () {
        String userID = "1000 "; // Replace with an actual user ID
        String role = dbConnect.getRole(userID);
        assertNotNull(role, "Expected a valid role to be returned");
    }

    @Test
    public void testGetRole_InvalidUser () {
        String userID = "324567 "; // Replace with a non-existent user ID
        String role = dbConnect.getRole(userID);
        assertNull(role, "Expected no role to be returned for a non-existent user");
    }

    @Test
    public void testCloseConnection() {
        dbConnect.closeConnection();
        // You can check if the connection is closed by trying to get it again
        Connection connection = DbConnect.getMysqlConnection();
        assertNull(connection, "Expected connection to be closed");
    }

    @Test
    public void testGetStudentsInCurriculum() {
        String subjectId = "9"; // Replace with an actual subject ID
        ArrayList<String> studentIds = dbConnect.getStudentsInCurriculum(subjectId);
        assertNotNull(studentIds, "Expected a list of student IDs to be returned");
        // You can add more assertions based on expected results
    }
}