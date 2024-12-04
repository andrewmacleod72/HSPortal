import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class DbConnectTest {

    private DbConnect dbConnect;

    @BeforeEach
    public void setUp() {
        dbConnect = new DbConnect(); // This will attempt to connect to the database
    }

    @Test
    public void testValidateUsername_Valid() {
        String userID = "4";
        assertTrue(dbConnect.validateUsername(userID), "Username should be valid");
    }

    @Test
    public void testValidateUsername_Invalid() {
        String userID = "99999 ";
        assertFalse(dbConnect.validateUsername(userID), "Username should be invalid");
    }

    @Test
    public void testValidatePassword_Valid() {
        String userID = "4";
        String password = "Albatros09";
        assertTrue(dbConnect.validatePassword(password, userID), "Password should be valid");
    }

    @Test
    public void testValidatePassword_Invalid() {
        String userID = "4";
        String password = "wrongPassword";
        assertFalse(dbConnect.validatePassword(password, userID), "Password should be invalid");
    }

    @Test
    public void testExecuteQuery_Valid() {
        String query = "SELECT Role FROM User WHERE UserID = '4'";
        String expectedRole = "Student";
        String result = dbConnect.executeQuery(query, "Role");
        assertEquals(expectedRole, result, "The role should match the expected value");
    }

    @Test
    public void testExecuteQuery_NoResult() {
        String query = "SELECT Role FROM User WHERE UserID = '2345 '";
        String result = dbConnect.executeQuery(query, "Role");
        assertNull(result, "The result should be null for a non-existent user");
    }

    @Test
    public void testSignUpSchool_Success() {
        String schoolName = "The Glasgow Academy";
        String address = "42 Example St";
        String phone = "1234567890";
        String email = "tga@school.com";
        String password = "password";

        assertTrue(dbConnect.signUpSchool(schoolName, address, phone, email, password), "School sign-up should be successful");
    }

    @Test
    public void testGetManagerSchoolID_Valid() {
        String email = "help@staloysius.org.uk";
        String expectedSchoolID = "1";

        String result = dbConnect.getManagerSchoolID(email);
        assertEquals(expectedSchoolID, result, "The SchoolID should match the expected value");
    }

    @Test
    public void testGetStudentsInCurriculum() {
        String subjectId = "2";
        ArrayList<String> studentIds = dbConnect.getStudentsInCurriculum(subjectId);


        assertNotNull(studentIds, "The list of student IDs should not be null");
        assertFalse(studentIds.isEmpty(), "The list of student IDs should not be empty");
    }

    @Test
    public void testCloseConnection() {
        dbConnect.closeConnection(); // Close the connection
    }
}