import java.util.ArrayList;

public class TeacherClass {
    private String subjectId;
    private String subject_name;
    private String max_marks;
    private String pass_marks;
    private ArrayList<Student> students;
    private ArrayList<TeachingMaterial> teachingMaterials;

    // Constructor
    public TeacherClass(String subjectId, String subject_name, String max_marks, String pass_marks,
                        ArrayList<Student> students, ArrayList<TeachingMaterial> teachingMaterials) {
        this.subjectId = subjectId;
        this.subject_name = subject_name;
        this.max_marks = max_marks;
        this.pass_marks = pass_marks;
        this.students = students;
        this.teachingMaterials = teachingMaterials;
    }

    // Getters and Setters
    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectName() {
        return subject_name;
    }

    public void setSubjectName(String subject_name) {
        this.subject_name = subject_name;
    }

    public String getMaxMarks() {
        return max_marks;
    }

    public void setMaxMarks(String max_marks) {
        this.max_marks = max_marks;
    }

    public String getPassMarks() {
        return pass_marks;
    }

    public void setPassMarks(String pass_marks) {
        this.pass_marks = pass_marks;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }


    public ArrayList<TeachingMaterial> getTeachingMaterials() {
        return teachingMaterials;
    }

    public void setTeachingMaterials(ArrayList<TeachingMaterial> teachingMaterials) {
        this.teachingMaterials = teachingMaterials;
    }

}
