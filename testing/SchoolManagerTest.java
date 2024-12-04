//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SchoolManagerTest {
    private SchoolManager schoolmanager;
    User.Role role = null;

    public SchoolManagerTest() {
    }

    @BeforeEach
    public void setUp() {
        this.schoolmanager = new SchoolManager(10, "group18", "HighSchool@gmail.com", "10", "Border Academy", "Active", "123-456-7890", "123 London Road", 5, "Mathematics, Computing science", 2);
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
        Assertions.assertEquals("Active", this.schoolmanager.getStatus(), "Status should be 'Active'");
    }

    @Test
    public void testSetStatus() {
        this.schoolmanager.setStatus("Inactive");
        Assertions.assertEquals("Inactive", this.schoolmanager.getStatus(), "Status should be updated to 'Inactive'");
    }

    @Test
    public void testGetPhoneNumber() {
        Assertions.assertEquals("123-456-7890", this.schoolmanager.getPhoneNumber(), "Phone Number should be '123-456-7890'");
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
        Assertions.assertEquals("Mathematics, Computing science", this.schoolmanager.getSubjectsPassedReq(), "Subjects Passed Requirement should be 'Mathematics, Computing science'");
    }

    @Test
    public void testSetSubjectsPassedReq() {
        this.schoolmanager.setSubjectsPassedReq("Mathematics, Computing science");
        Assertions.assertEquals("Mathematics, Computing science", this.schoolmanager.getSubjectsPassedReq(), "Subjects Passed Requirement should be updated to 'Mathematics, Computing science'");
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
