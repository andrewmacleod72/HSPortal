import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class AdminTest {

    private Admin admin;
    private ArrayList<SchoolManager> schools;
    private ArrayList<SchoolManager> approvedSchools;
    private ArrayList<SchoolManager> pendingSchools;


//
    @BeforeEach
    public void setUp() {


        schools = new ArrayList<>();
        approvedSchools = new ArrayList<>();
        pendingSchools = new ArrayList<>();
        admin = new Admin("1000 ", schools, approvedSchools, pendingSchools);
    }

    @Test
    public void testAddSchool() {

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



        SchoolManager school = new SchoolManager("1", "help@staloysius.org.uk", "St Aloysius College", false,
                "07884444273", "45 hill street",5 , 2, 3, students, teachers, subjects, waitingResetS, waitingResetT);
        admin.addSchool(school);

        assertTrue(schools.contains(school), "School should be added to the list of all schools");
        assertTrue(pendingSchools.contains(school), "School should be added to the list of pending schools");
    }

    @Test
    public void testApproveSchool() {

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


        SchoolManager school = new SchoolManager("1", "help@staloysius.org.uk", "St Aloysius College", false,
                "07884444273", "45 hill street",5 , 2, 3, students, teachers, subjects, waitingResetS, waitingResetT);
        admin.addSchool(school);
        admin.approveSchool(school);

        assertFalse(pendingSchools.contains(school), "School should be removed from the list of pending schools");
        assertTrue(approvedSchools.contains(school), "School should be added to the list of approved schools");
    }

    @Test
    public void testGetAllSchools() {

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

        SchoolManager school1 = new SchoolManager("1", "help@staloysius.org.uk", "St Aloysius College", false,
                "07884444273", "45 hill street",5 , 2, 3, students, teachers, subjects, waitingResetS, waitingResetT);

        admin.addSchool(school1);


        ArrayList<SchoolManager> allSchools = admin.getAllSchools();
        assertEquals(1, allSchools.size(), "There should be 2 schools in the list");
        assertTrue(allSchools.contains(school1), "School1 should be in the list of all schools");

    }

    @Test
    public void testGetApprovedSchools() {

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

        SchoolManager school = new SchoolManager("1", "help@staloysius.org.uk", "St Aloysius College", false,
                "07884444273", "45 hill street",5 , 2, 3, students, teachers, subjects, waitingResetS, waitingResetT);
        admin.addSchool(school);
        admin.approveSchool(school);

        ArrayList<SchoolManager> approved = admin.getApprovedSchools();
        assertEquals(1, approved.size(), "There should be 1 approved school");
        assertTrue(approved.contains(school), "Approved school should be in the list of approved schools");
    }

    @Test
    public void testGetPendingSchools() {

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

        SchoolManager school1 = new SchoolManager("1", "help@staloysius.org.uk", "St Aloysius College", false,
                "07884444273", "45 hill street",5 , 2, 3, students, teachers, subjects, waitingResetS, waitingResetT);

        admin.addSchool(school1);


        ArrayList<SchoolManager> pending = admin.getPendingSchools();
        assertEquals(1, pending.size(), "There should be 2 pending schools");
        assertTrue(pending.contains(school1), "School1 should be in the list of pending schools");

    }
}