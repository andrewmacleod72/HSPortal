import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {

    private Student student;
    public ArrayList<Subject> subjects;

    @BeforeEach
    public void setUp() {
        // Initialize subjects list and Student object before each test
        File examplePDF = new File("example.pdf");

        ArrayList<TeachingMaterial> teachingmaterials = new ArrayList<>();
        teachingmaterials.add(new TeachingMaterial("1", "2024/01/04", "pythagoras", examplePDF, "999" , "256","7"));


        subjects = new ArrayList<>();
        subjects.add(new Subject("7", false, "Art", "100", "30" , "9", false, teachingmaterials ,100 ));
        subjects.add(new Subject("1" , true, "Mathematics", "100", "50", "9", false, teachingmaterials , 100 ));
        subjects.add(new Subject("4" , false, "Computing Science", "100", "50", "9", false,teachingmaterials , 100));

        student = new Student("123", "alexbeattie@khaoticevents.com", "1", "Alex",
                "Beattie", "20", "10", subjects, true, "s6");
    }

    @Test
    public void testConstructorAndGetters() {
        // Test constructor and getter methods
        assertEquals("123", student.getStudentID(), "Student ID should be '123'");
        assertEquals("Alex", student.getFirstname(), "Firstname should be 'Alex'");
        assertEquals("Beattie", student.getSurname(), "Surname should be 'Beattie'");
        assertEquals("20", student.getMerit(), "Merit should be '20'");
        assertEquals("10", student.getDemerit(), "Demerit should be '10'");
        assertEquals(subjects, student.getSubjects(), "Subjects should match the initialized list");
        assertEquals(true , student.getEarnedCertificate(), "The student has earned the certificate");
        assertEquals("s6" , student.getSchoolYear(), "Student ID should be 's6'" );
    }

    @Test
    public void testSetFirstname() {
        // Test setter for firstname
        student.setFirstname("Alex");
        assertEquals("Alex", student.getFirstname(), "Firstname should be updated to 'Alex'");
    }

    @Test
    public void testSetSurname() {
        // Test setter for surname
        student.setSurname("Beattie");
        assertEquals("Beattie", student.getSurname(), "Surname should be updated to 'Beattie'");
    }

    @Test
    public void testSetMerit() {
        // Test setter for merit
        student.setMerit("20");
        assertEquals("20", student.getMerit(), "Merit should be updated to '20'");
    }

    @Test
    public void testSetDemerit() {
        // Test setter for demerit
        student.setDemerit("10");
        assertEquals("10", student.getDemerit(), "Demerit should be updated to '10'");
    }

    @Test
    public void testSetSubjects() {
        // Test setter for subjects
        File examplePDF = new File("example.pdf");

        ArrayList<TeachingMaterial> teachingmaterials = new ArrayList<>();
        teachingmaterials.add(new TeachingMaterial("1", "2024/01/04", "pythagoras", examplePDF, "999" , "256","7"));


        ArrayList<Subject> newSubjects = new ArrayList<>();
        newSubjects.add(new Subject("4" , false, "Chemisty", "100", "50", "9", false,teachingmaterials  ,100 ));
        student.setSubjects(newSubjects);
        assertEquals(newSubjects, student.getSubjects(), "Subjects should be updated to the new list");
    }
}