import db.DbConnect;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repos.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DbConnectTest {

    private UserRepo userRepo;
    private SchoolManagerRepo managerRepo;
    private SubjectRepo subjectRepo;
    private StudentRepo studentRepo;
    private TeacherRepo teacherRepo;
    private AttendanceRepo attendanceRepo;
    private TeachingMaterialRepo materialRepo;

    // This will hold the connection for cleanup
    private Connection connection;

    @BeforeEach
    public void setUp() {
        // Initialize repositories
        userRepo = new UserRepo();
        managerRepo = new SchoolManagerRepo();
        subjectRepo = new SubjectRepo();
        studentRepo = new StudentRepo();
        teacherRepo = new TeacherRepo();
        attendanceRepo = new AttendanceRepo();
        materialRepo = new TeachingMaterialRepo();

        // Get a new connection for the tests
        connection = DbConnect.getMysqlConnection(); // Assuming this method does not throw SQLException
    }

    @AfterEach
    public void tearDown() {
        // Close the connection after each test
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Test
    public void testValidateUsername_ValidUser () {
        String userID = "1000"; // Replace with an actual user ID in your test database
        boolean result = userRepo.validateUsername(userID);
        assertTrue(result, "Expected user to be valid");
    }

    @Test
    public void testValidateUsername_InvalidUser () {
        String userID = "234567654"; // Replace with a non-existent user ID
        boolean result = userRepo.validateUsername(userID);
        assertFalse(result, "Expected user to be invalid");
    }

    @Test
    public void testValidatePassword_ValidCredentials() {
        String userID = "1000"; // Replace with an actual user ID
        String password = "12345"; // Replace with the correct password
        boolean result = userRepo.validatePassword(password, userID);
        assertTrue(result, "Expected password to be valid for the user");
    }

    @Test
    public void testValidateUsername_ThrowsSQLException() {
        // Simulate a scenario that causes SQLException
        assertThrows(SQLException.class, () -> {
            userRepo.validatePassword("test",null); // Assuming null causes an exception
        });
    }

    @Test
    public void testExecuteQuery_ValidQuery() {
        String query = "SELECT Role FROM User WHERE UserID = '1000'"; // Replace with an actual user ID
        String result = userRepo.executeQuery(query, "Role");
        assertNotNull(result, "Expected a valid role to be returned");
    }

    @Test
    public void testExecuteQuery_NoResult() {
        String query = "SELECT Role FROM User WHERE UserID = '234534535'"; // Replace with a non-existent user ID
        String result = userRepo.executeQuery(query, "Role");
        assertNull(result, "Expected no role to be returned for a non-existent user");
    }

    @Test
    public void testSignUpSchool_Success() {
        String schoolName = "Test School";
        String address = "123 Test St";
        String phone = "1234567890";
        String email = "test@school.com";
        String password = "password";

        boolean result = managerRepo.signUpSchool(schoolName, address, phone, email, password);
        assertTrue(result, "Expected school sign-up to be successful");
    }

    @Test
    public void testGetRole_ValidUser () {
        String userID = "1000"; // Replace with an actual user ID
        String role = userRepo.getRole(userID);
        assertNotNull(role, "Expected a valid role to be returned");
    }

    @Test
    public void testGetRole_InvalidUser () {
        String userID = "234567654"; // Replace with a non-existent user ID
        String role = userRepo.getRole(userID);
        assertNull(role, "Expected no role to be returned for a non-existent user");
    }


    @Test
    public void testGetAllStudentsForSchool() {
        List<String> students = studentRepo.getStudentIdsForSchool("1");
        assertNotNull(students, "Expected a list of students to be returned");
        assertFalse(students.isEmpty(), "Expected the student list to not be empty");
    }

    @Test
    public void testGetTeacherNameByID_Valid() {
        String teacherID = "3"; // Replace with an actual teacher ID
        String teacher = teacherRepo.getFirstname(teacherID);
        assertNotNull(teacher, "Expected a valid teacher to be returned");
    }

    @Test
    public void testGetTeacherByID_Invalid() {
        String teacherID = "T9999"; // Replace with a non-existent teacher ID
        String teacher = teacherRepo.getFirstname(teacherID);
        assertNull(teacher, "Expected no teacher to be returned for a non-existent ID");
    }


    @Test
    public void testGetAverageAttendanceForSubject() {
        String subjectID = "7"; // Use a valid subject ID
        float result = attendanceRepo.getAverageAttendance(subjectID);

        // Assuming the expected average attendance is known
        float expectedAverage = 75.0f; // Replace with the expected average attendance

        // Assert that the result is as expected
        assertEquals(expectedAverage, result, 0.01, "Expected average attendance does not match the result");
    }

    @Test
    public void testGetTeachingMaterials() {
        List<String> materials = materialRepo.getTeachingMaterialIDs("3");
        assertNotNull(materials, "Expected a list of all teacher Ids to be returned");
        assertFalse(materials.isEmpty(), "Expected the teaching materials list to not be empty");
    }
}