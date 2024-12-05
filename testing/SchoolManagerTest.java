//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;

public class SchoolManagerTest {
    private SchoolManager schoolmanager;
    User.Role role = null;

    public SchoolManagerTest() {
    }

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


        ArrayList<Student>  waitingResetS = new ArrayList<>();
        ArrayList<Teacher>  waitingResetT = new ArrayList<>();


        this.schoolmanager = new SchoolManager("10", "HighSchool@gmail.com", "Border Academy", true, "0141245672", "123 London Road", 5, 2, 2,students, teachers, subjects,waitingResetS , waitingResetT );
    }

    @Test
    public void testGetSchoolId() {
        Assertions.assertEquals("10", this.schoolmanager.getSchoolId(), "School ID should be '10'");
    }

    @Test
    public void testGetSchoolName() {
        Assertions.assertEquals("Border Academy", this.schoolmanager.getSchoolName(), "School Name should be 'Border Academy'");
    }

    @Test
    public void testSetSchoolName() {
        this.schoolmanager.setSchoolName("Boclair Academy");
        Assertions.assertEquals("Boclair Academy", this.schoolmanager.getSchoolName(), "School Name should be updated to 'Boclair Academy'");
    }

    @Test
    public void testGetStatus() {
        Assertions.assertEquals(true, this.schoolmanager.getStatus(), "Status should be 'true'");
    }

    @Test
    public void testSetStatus() {
        this.schoolmanager.setStatus(false);
        Assertions.assertEquals(false, this.schoolmanager.getStatus(), "Status should be updated to 'Inactive'");
    }

    @Test
    public void testGetPhoneNumber() {
        Assertions.assertEquals("0141245672", this.schoolmanager.getPhoneNumber(), "Phone Number should be '0141245672'");
    }

    @Test
    public void testSetPhoneNumber() {
        this.schoolmanager.setPhoneNumber("098-765-4321");
        Assertions.assertEquals("098-765-4321", this.schoolmanager.getPhoneNumber(), "Phone Number should be updated to '098-765-4321'");
    }

    @Test
    public void testGetAddress() {
        Assertions.assertEquals("123 London Road", this.schoolmanager.getAddress(), "Address should be '123 London Road'");
    }

    @Test
    public void testSetAddress() {
        this.schoolmanager.setAddress("185 West Princes Street");
        Assertions.assertEquals("185 West Princes Street", this.schoolmanager.getAddress(), "185 West Princes Street'");
    }

    @Test
    public void testGetMaxOptional() {
        Assertions.assertEquals(5, this.schoolmanager.getMaxOptional(), "Max Optional should be 5");
    }

    @Test
    public void testSetMaxOptional() {
        this.schoolmanager.setMaxOptional(10);
        Assertions.assertEquals(10, this.schoolmanager.getMaxOptional(), "Max Optional should be updated to 10");
    }

    @Test
    public void testGetSubjectsPassedReq() {
        Assertions.assertEquals("2", this.schoolmanager.getSubjectsPassedReq(), "Subjects Passed Requirement should be '2'");
    }

    @Test
    public void testSetSubjectsPassedReq() {
        this.schoolmanager.setSubjectsPassedReq(Integer.parseInt("4"));
        Assertions.assertEquals("4", this.schoolmanager.getSubjectsPassedReq(), "Subjects Passed Requirement should be updated to 4");
    }

    @Test
    public void testGetMinOptional() {
        Assertions.assertEquals(2, this.schoolmanager.getMinOptional(), "Min Optional should be 2");
    }

    @Test
    public void testSetMinOptional() {
        this.schoolmanager.setMinOptional(3);
        Assertions.assertEquals(3, this.schoolmanager.getMinOptional(), "Min Optional should be updated to 3");
    }
}
