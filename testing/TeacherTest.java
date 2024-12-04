import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TeacherTest {

    private Teacher teacher;
    User.Role role = null;

    @BeforeEach
    public void setUp() {
        // Initialize a Teacher object before each test
        role = User.Role.TEACHER;
        ArrayList<Subject> subjects = new ArrayList<>();
        subjects.add(new Subject(444, true, "Maths", 100, 50, "100", false, 100));
        subjects.add(new Subject(555, true, "English", 100, 70, "100", false, 98));
        subjects.add(new Subject(472, false, "Computer Science", 100, 50, "100", true, 97));
        subjects.add(new Subject(100, false, "PhysicsA", 100, 50, "100", false, 100));
        subjects.add(new Subject(101, false, "PhysicsB", 100, 50, "100", false, 75));
        subjects.add(new Subject(102, false, "PhysicsC", 100, 50, "100", false, 80));

        teacher = new Teacher("60",  role, "AndrewMcleod@followfollow.org.uk", "9", "1999-11-24" , "Andrew" ,  "Mcleod" , subjects );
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