import java.util.ArrayList;

public class Subject {
    private String subject_id;
    private boolean core_subject, pending;
    private String subject_name;
    private String max_marks;
    private String pass_marks;
    private float attendance;
    private String school_id;

    private ArrayList<TeachingMaterial> teachMaterial;

    public Subject(String subject_id, boolean core_subject, String subject_name, String max_marks, String pass_marks, String school_id, boolean pending, ArrayList<TeachingMaterial> teachMaterial, float attendance){
        this.subject_id = subject_id;
        this.core_subject = core_subject;
        this.subject_name = subject_name;
        this.max_marks = max_marks;
        this.pass_marks = pass_marks;
        this.school_id = school_id;
        this.pending = pending;
        this.teachMaterial = new ArrayList<>();
        this.attendance = attendance;
    }

    public boolean isPending() {
        return pending;
    }

    public float getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public void setPending(boolean pending) {
        this.pending = pending;
    }

    public String getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(String subject_id) {
        this.subject_id = subject_id;
    }

    public boolean isCore_subject() {
        return core_subject;
    }

    public void setCore_subject(boolean core_subject) {
        this.core_subject = core_subject;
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

    public String getSchool_id() {
        return school_id;
    }

    public void setSchool_id(String school_id) {
        this.school_id = school_id;
    }

    public ArrayList<TeachingMaterial> getTeachMaterial() {
        return teachMaterial;
    }

    public void setTeachMaterial(ArrayList<TeachingMaterial> teachMaterial) {
        this.teachMaterial = teachMaterial;
    }
}
