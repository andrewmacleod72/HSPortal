import java.util.ArrayList;

public class TeacherClass {
    private String teacherClassID;
    private String subject_name;
    private String max_marks;
    private String pass_marks;
    private ArrayList<Student> students;
    private ArrayList<TeachingMaterial> teachingMaterials;

    // Constructor
    public TeacherClass(String teacherClassID, String subject_name, String max_marks, String pass_marks,
                        ArrayList<Student> students, ArrayList<TeachingMaterial> teachingMaterials) {
        this.teacherClassID = teacherClassID;
        this.subject_name = subject_name;
        this.max_marks = max_marks;
        this.pass_marks = pass_marks;
        this.students = students;
        this.teachingMaterials = teachingMaterials;
    }

    // Getters and Setters
    public String getTeacherClassID() {
        return teacherClassID;
    }

    public void setTeacherClassID(String teacherClassID) {
        this.teacherClassID = teacherClassID;
    }

    public String getSubject_name() {
        return subject_name;
    }

    public void setSubject_name(String subject_name) {
        this.subject_name = subject_name;
    }

    public String getMax_marks() {
        return max_marks;
    }

    public void setMax_marks(String max_marks) {
        this.max_marks = max_marks;
    }

    public String getPass_marks() {
        return pass_marks;
    }

    public void setPass_marks(String pass_marks) {
        this.pass_marks = pass_marks;
    }

    public ArrayList<TeachingMaterial> getTeachingMaterials() {
        return teachingMaterials;
    }

    public void setTeachingMaterials(ArrayList<TeachingMaterial> teachingMaterials) {
        this.teachingMaterials = teachingMaterials;
    }

}
