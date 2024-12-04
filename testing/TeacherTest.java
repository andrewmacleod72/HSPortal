import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeacherTest {

    private Teacher teacher;
    User.Role role = null;

    @BeforeEach
    public void setUp() {
        // Initialize a Teacher object before each test
        teacher = new Teacher(60, "TestingPassword", User.Role.TEACHER, "AndrewMcleod@followfollow.org.uk", "9", "1999-11-24");
    }

    @Test
    public void testGetTeacherId() {
        // Test that the teacherId is correctly set and retrieved
        assertEquals("60", teacher.getTeacherId(), "Teacher ID should be '60'");
    }

    @Test
    public void testGetDob() {
        // Test that the date of birth is correctly set and retrieved
        assertEquals("1999-11-24", teacher.getDob(), "Date of Birth should be '1999-11-24'");
    }

    @Test
    public void testSetDob() {
        // Test the setter method for date of birth
        teacher.setDob("1995-05-05");
        assertEquals("1995-05-05", teacher.getDob(), "Date of Birth should be updated to '1995-05-05'");
    }

    @Test
    public void testConstructor() {
        // Test that the constructor initializes the object correctly
        assertEquals("60", teacher.getTeacherId(), "Teacher ID should be '60'");
        assertEquals("1999-11-24", teacher.getDob(), "Date of Birth should be '1999-11-24'");
    }
}