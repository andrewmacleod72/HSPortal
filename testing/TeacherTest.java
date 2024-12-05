import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;

public class TeacherTest {

    private Teacher teacher;
    User.Role role = null;

    @BeforeEach
    public void setUp() {

        File examplePDF = new File("example.pdf");

        ArrayList<TeachingMaterial> teachingmaterials = new ArrayList<>();
        teachingmaterials.add(new TeachingMaterial("1", "2024/01/04", "pythagoras", examplePDF, "999" , "256","7"));



        ArrayList<Subject> subjects = new ArrayList<>();
        subjects.add(new Subject("7", false, "Art", "100", "30" , "9", false, teachingmaterials ,100 ));
        subjects.add(new Subject("1" , true, "Mathematics", "100", "50", "9", false, teachingmaterials , 100 ));
        subjects.add(new Subject("4" , false, "Computing Science", "100", "50", "9", false,teachingmaterials , 100));

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("112", "jamessmith@gmail.com", "999", "James", "Smith", "50","10", subjects, true,"s1" ));


        ArrayList<TeacherClass>  teacherclasses = new ArrayList<>();
        teacherclasses.add(new TeacherClass("7", "1st year Mathematics", "100",  "50" , students , teachingmaterials));


        ArrayList<Teacher> teachers = new ArrayList<>();
        teachers.add(new Teacher("328", "liamjohnson@gmail.com", "999", "1980/03/01", "Liam", "Johnson", teacherclasses ));


        // Initialize a Teacher object before each test


        teacher = new Teacher("60",  "AndrewMcleod@followfollow.org.uk", "9", "1999-11-24" , "Andrew" ,  "Mcleod" , teacherclasses );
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