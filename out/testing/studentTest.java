import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class studentTest {

    private Student student;

    @BeforeEach
    public void setUp() {
        User.Role role = null;
        // Create a new Student object before each test
        student = new Student(1, "Albatros09", role.STUDENT, "jconsidine22@stals.org.uk", "schoolId", "Joseph", "Considine", 10, 5);
    }

    @Test
    public void testGetStudentID() {
        // Test the getStudentID method
        assertEquals(1, student.getStudentID());
    }

    @Test
    public void testGetFirstname() {
        // Test the getFirstname method
        assertEquals("Joseph", student.getFirstname());
    }

    @Test
    public void testGetLastname() {
        // Test the getLastname method
        assertEquals("Considine", student.getLastname());
    }

    @Test
    public void testGetMeritC() {
        // Test the getMeritC method
        assertEquals(10, student.getMeritC());
    }

    @Test
    public void testGetDemeritC() {
        // Test the getDemeritC method
        assertEquals(5, student.getDemeritC());
    }

    @Test
    public void testSetFirstname() {
        // Test the setFirstname method
        student.setFirstname("Connor");
        assertEquals("Connor", student.getFirstname());
    }

    @Test
    public void testSetLastname() {
        // Test the setLastname method
        student.setLastname("Mcphie");
        assertEquals("Mcphie", student.getLastname());
    }



}